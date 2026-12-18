package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.PedidoInputDTO;
import br.com.sistema_de_vendas.dtos.PedidoItemInputDTO;
import br.com.sistema_de_vendas.dtos.PedidoResponseDTO;
import br.com.sistema_de_vendas.dtos.TransportadoraResponseDTO;
import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.Enum.Frete;
import br.com.sistema_de_vendas.models.Enum.PedidoStatus;
import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.models.PedidoItemModel;
import br.com.sistema_de_vendas.models.PedidoModel;
import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.PedidoRepository;
import br.com.sistema_de_vendas.repositories.PrazoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
/**
 * Serviço de orquestração de pedidos: valida regras de frete, UF, cliente,
 * prazo e tabela, delega o cálculo de itens ao {@link PedidoItemService} e
 * consolida os totais do pedido.
 */
public class PedidoService {

    private final TabelaPrecoService tabelaPrecoService;
    private final UsuarioService usuarioService;
    private final PedidoItemService pedidoItemService;
    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final TransportadoraService transportadoraService;
    private final PastaRepository pastaRepository;
    private final PrazoRepository prazoRepository;

    /**
     * Cadastra um novo pedido após validar pasta, frete/transportadora,
     * cabeçalho e cálculo de itens.
     */
    @Transactional
    public PedidoResponseDTO cadastrar(PedidoInputDTO dto) {
        PedidoModel pedido = new PedidoModel();

        PastaModel pasta = buscarPasta(dto.pastaId());
        pedido.setPasta(pasta);
        aplicarFreteETransportadora(pedido, dto);

        aplicarDadosCabecalhoETotais(pedido, dto);

        return PedidoResponseDTO.fromModel(pedidoRepository.save(pedido));
    }

    /**
     * Atualiza um pedido existente recalculando cabeçalho, frete e itens.
     * Os novos itens são montados antes de limpar a coleção atual para evitar
     * mutação parcial caso ocorra falha de validação no meio do processamento.
     */
    @Transactional
    public PedidoResponseDTO atualizar(Long id, PedidoInputDTO dto) {
        PedidoModel pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Pedido não encontrado"));

        PastaModel pasta = buscarPasta(dto.pastaId());
        pedido.setPasta(pasta);
        aplicarFreteETransportadora(pedido, dto);

        // Monta e valida todos os itens antes de substituir os itens atuais do pedido.
        TabelaPrecoModel tabelaPreco = buscarTabelaPreco(dto.tabelaPrecoId());
        PrazoModel prazo = buscarPrazo(dto.prazoId());
        String estado = resolverEstado(dto);
        List<PedidoItemModel> novosItens = montarItens(dto, tabelaPreco, estado, prazo);

        pedido.getItens().clear();
        aplicarCabecalho(pedido, dto, tabelaPreco, prazo, estado);
        recalcularTotais(pedido, novosItens);

        return PedidoResponseDTO.fromModel(pedidoRepository.save(pedido));
    }

    /** Busca um pedido pelo identificador ou lança {@link BusinessException}. */
    @Transactional(readOnly = true)
    public PedidoResponseDTO buscarPorId(Long id) {
        return pedidoRepository.findById(id).map(PedidoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Pedido não encontrado"));
    }

    /** Lista todos os pedidos cadastrados. */
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listar() {
        return pedidoRepository.findAll().stream().map(PedidoResponseDTO::fromModel).toList();
    }

    /** Lista pedidos associados a um vendedor específico. */
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPorUsuario(UUID usuarioId) {
        return pedidoRepository.findAllByVendedorId(usuarioId).stream().map(PedidoResponseDTO::fromModel)
                .toList();
    }

    /** Lista pedidos com status {@link PedidoStatus#PARADO}. */
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPedidosParados() {
        return pedidoRepository.findAllByStatus(PedidoStatus.PARADO).stream()
                .map(PedidoResponseDTO::fromModel).toList();
    }

    /** Lista pedidos associados a um cliente específico. */
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPorClienteEUsuario(UUID clienteId, UUID usuarioId) {
        return pedidoRepository.findAllByClienteIdAndVendedorId(clienteId, usuarioId).stream()
                .map(PedidoResponseDTO::fromModel).toList();
    }

    /** Remove um pedido se existir; retorna {@code false} quando não encontrado. */
    @Transactional
    public boolean deletar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            return false;
        }
        pedidoRepository.deleteById(id);
        return true;
    }

    /**
     * Monta o cabeçalho e os totais do pedido para o fluxo de cadastro.
     */
    private void aplicarDadosCabecalhoETotais(PedidoModel pedido, PedidoInputDTO dto) {
        TabelaPrecoModel tabelaPreco = buscarTabelaPreco(dto.tabelaPrecoId());
        PrazoModel prazo = buscarPrazo(dto.prazoId());
        String estado = resolverEstado(dto);

        aplicarCabecalho(pedido, dto, tabelaPreco, prazo, estado);
        List<PedidoItemModel> itens = montarItens(dto, tabelaPreco, estado, prazo);
        recalcularTotais(pedido, itens);
    }

    /**
     * Associa cliente (quando informado), vendedor, tabela, prazo, desconto e UF.
     */
    private void aplicarCabecalho(PedidoModel pedido, PedidoInputDTO dto, TabelaPrecoModel tabelaPreco,
            PrazoModel prazo, String estado) {
        if (dto.cliente() != null && dto.cliente().getDocumento() != null) {
            ClienteModel cliente = resolverCliente(dto);
            pedido.setCliente(cliente);
        }

        UsuarioModel vendedor = usuarioService.buscarPorId(dto.vendedorId())
                .orElseThrow(() -> new BusinessException("Vendedor não encontrado"));

        pedido.setEstado(estado);
        pedido.setDesconto(dto.desconto());
        pedido.setVendedor(vendedor);
        pedido.setTabelaPreco(tabelaPreco);
        pedido.setPrazo(prazo);
    }

    /** Resolve cliente existente por documento ou executa pré-cadastro PJ. */
    private ClienteModel resolverCliente(PedidoInputDTO dto) {
        String documento = dto.cliente().getDocumento();
        if (clienteService.existsByDocumento(documento)) {
            return clienteService.findByDocumento(documento);
        }
        String vendedorRef = dto.vendedorId() != null ? dto.vendedorId().toString() : null;
        return clienteService.preCadastroPJ(documento, vendedorRef);
    }

    /**
     * Prioriza UF informada explicitamente no DTO; caso contrário, tenta extrair
     * do endereço do cliente quando disponível.
     */
    private String resolverEstado(PedidoInputDTO dto) {
        String estado = "";

        if (dto.cliente() != null && dto.cliente().getDocumento() != null) {
            ClienteModel cliente = resolverCliente(dto);
            if (cliente.getEnderecoRegistro() != null && cliente.getEnderecoRegistro().getEstado() != null) {
                estado = cliente.getEnderecoRegistro().getEstado().trim().toUpperCase();
            }
        }

        if (dto.estado() != null && !dto.estado().isBlank()) {
            estado = dto.estado().trim().toUpperCase();
        }

        if (estado.length() != 2) {
            throw new BusinessException("Estado (UF) de destino é obrigatório para o cálculo do orçamento.");
        }
        return estado;
    }

    /** Aplica regra de frete e limpa transportadora quando o frete não é FOB. */
    private void aplicarFreteETransportadora(PedidoModel pedido, PedidoInputDTO dto) {
        pedido.setFrete(dto.frete());
        if (dto.frete() == Frete.FOB) {
            if (dto.transportadoraId() == null) {
                throw new BusinessException("Transportadora não informada");
            }
            TransportadoraResponseDTO transportadora = transportadoraService.findById(dto.transportadoraId());
            pedido.setTransportadora(transportadoraService.toModel(transportadora));
        } else {
            pedido.setTransportadora(null);
        }
    }

    /**
     * Valida e monta todos os itens delegando o cálculo ao
     * {@link PedidoItemService}.
     */
    private List<PedidoItemModel> montarItens(PedidoInputDTO dto, TabelaPrecoModel tabelaPreco,
            String estado, PrazoModel prazo) {
        if (dto == null || dto.itens() == null || dto.itens().isEmpty()) {
            throw new BusinessException("O pedido deve conter ao menos um item.");
        }

        List<PedidoItemModel> itens = new ArrayList<>(dto.itens().size());
        for (PedidoItemInputDTO itemDto : dto.itens()) {
            if (itemDto == null) {
                throw new BusinessException("Item do pedido não pode ser nulo.");
            }
            itens.add(pedidoItemService.montarItem(dto.desconto(), itemDto, tabelaPreco, estado, prazo));
        }
        return itens;
    }

    /**
     * Adiciona os itens ao pedido e consolida valores sem impostos, impostos e
     * bruto.
     */
    private void recalcularTotais(PedidoModel pedido, List<PedidoItemModel> itens) {
        BigDecimal valorTotalProdutos = BigDecimal.ZERO;
        BigDecimal impostos = BigDecimal.ZERO;
        BigDecimal valorTotalBruto = BigDecimal.ZERO;

        for (PedidoItemModel itemModel : itens) {
            pedido.adicionarItem(itemModel);
            valorTotalProdutos = valorTotalProdutos.add(itemModel.getValorTotalSemImpostos());
            impostos = impostos.add(itemModel.getValorIpi()).add(itemModel.getValorSt());
            valorTotalBruto = valorTotalBruto.add(itemModel.getValorBruto());
        }

        pedido.setValorTotalProdutos(valorTotalProdutos);
        pedido.setImpostos(impostos);
        pedido.setValorTotal(valorTotalBruto);
    }

    private PastaModel buscarPasta(Long pastaId) {
        return pastaRepository.findById(pastaId)
                .orElseThrow(() -> new BusinessException("Pasta não encontrada"));
    }

    private TabelaPrecoModel buscarTabelaPreco(Long tabelaPrecoId) {
        return tabelaPrecoService.buscarPorId(tabelaPrecoId)
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrada"));
    }

    private PrazoModel buscarPrazo(Long prazoId) {
        return prazoRepository.findById(prazoId)
                .orElseThrow(() -> new BusinessException("Prazo não encontrado"));
    }
}