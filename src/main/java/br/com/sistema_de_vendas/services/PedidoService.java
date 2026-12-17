package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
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
import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.models.PedidoItemModel;
import br.com.sistema_de_vendas.models.PedidoModel;
import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.Frete;
import br.com.sistema_de_vendas.models.Enum.PedidoStatus;
import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.PedidoRepository;
import br.com.sistema_de_vendas.repositories.PrazoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final TabelaPrecoService tabelaPrecoService;
    private final UsuarioService usuarioService;
    private final PedidoItemService pedidoItemService;
    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final TransportadoraService transportadoraService;
    private final PastaRepository pastaRepository;
    private final PrazoRepository prazoRepository; 

    @Transactional
    public PedidoResponseDTO cadastrar(PedidoInputDTO dto) {

        PedidoModel pedido = new PedidoModel();

        PastaModel pasta = pastaRepository.findById(dto.pastaId()).orElseThrow(() -> new BusinessException("Pasta não encontrada"));
        pedido.setPasta(pasta);
        if (dto.frete() == Frete.FOB) {
            if (dto.transportadoraId() == null) {
                throw new BusinessException("Transportadora não informada");
            }
            TransportadoraResponseDTO transportadora = transportadoraService.findById(dto.transportadoraId());
            pedido.setTransportadora(transportadoraService.toModel(transportadora));
        }

        aplicarDadosCabecalhoETotais(pedido, dto);

        return PedidoResponseDTO.fromModel(pedidoRepository.save(pedido));
    }

    @Transactional
    public PedidoResponseDTO atualizar(Long id, PedidoInputDTO dto) {

        PedidoModel pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Pedido não encontrado"));

        if (dto.frete() == Frete.FOB) {
            if (dto.transportadoraId() == null) {
                throw new BusinessException("Transportadora não informada");
            }
            TransportadoraResponseDTO transportadora = transportadoraService.findById(dto.transportadoraId());
            pedido.setTransportadora(transportadoraService.toModel(transportadora));
        }

        pedido.getItens().clear();
        aplicarDadosCabecalhoETotais(pedido, dto);

        return PedidoResponseDTO.fromModel(pedidoRepository.save(pedido));
    }

    @Transactional(readOnly = true)
    public PedidoResponseDTO buscarPorId(Long id) {
        return pedidoRepository.findById(id).map(PedidoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Pedido não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listar() {
        return pedidoRepository.findAll().stream().map(PedidoResponseDTO::fromModel).toList();
    }

    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPorUsuario(UUID usuarioId) {
        return pedidoRepository.findAllByVendedorId(usuarioId).stream().map(PedidoResponseDTO::fromModel)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPedidosParados(){
        return pedidoRepository.findAllByStatus(PedidoStatus.PARADO).stream()
                .map(PedidoResponseDTO::fromModel).toList();
    }


    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> listarPorCliente(UUID clienteId) {
        return pedidoRepository.findAllByClienteId(clienteId).stream()
                .map(PedidoResponseDTO::fromModel).toList();
    }

    @Transactional
    public boolean deletar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            return false;
        }
        pedidoRepository.deleteById(id);
        return true;
    }

    private void aplicarDadosCabecalhoETotais(PedidoModel pedido, PedidoInputDTO dto) {
        String estado = "";
        if (dto.cliente() != null && dto.cliente().getDocumento() != null) {
            ClienteModel cliente;
            if (clienteService.existsByDocumento(dto.cliente().getDocumento())) {
                cliente = clienteService.findByDocumento(dto.cliente().getDocumento());
            } else {
                cliente = clienteService.preCadastroPJ(dto.cliente().getDocumento(), dto.vendedorId().toString());
            }
            pedido.setCliente(cliente);
            estado = cliente.getEnderecoRegistro().getEstado();
        }
        if (dto.estado() != null && !dto.estado().isBlank()) {
            estado = dto.estado().trim().toUpperCase();
        }

        if (estado.length() != 2) {
            throw new BusinessException("Estado (UF) de destino é obrigatório para o cálculo do orçamento.");
        }

        UsuarioModel vendedor = usuarioService.buscarPorId(dto.vendedorId())
                .orElseThrow(() -> new BusinessException("Vendedor não encontrado"));

        TabelaPrecoModel tabelaPreco = tabelaPrecoService.buscarPorId(dto.tabelaPrecoId())
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrada"));

        pedido.setEstado(estado);
        pedido.setDesconto(dto.desconto());
        pedido.setVendedor(vendedor);
        pedido.setTabelaPreco(tabelaPreco);
        pedido.setDesconto(dto.desconto());

        PrazoModel prazo = prazoRepository.findById(dto.prazoId())
                .orElseThrow(() -> new BusinessException("Prazo não encontrado"));
        pedido.setPrazo(prazo);

        BigDecimal valorTotalProdutos = BigDecimal.ZERO;
        BigDecimal impostos = BigDecimal.ZERO;
        BigDecimal valorTotalBruto = BigDecimal.ZERO;

        for (PedidoItemInputDTO itemDto : dto.itens()) {
            PedidoItemModel itemModel = pedidoItemService.montarItem(dto.desconto(), itemDto, tabelaPreco,
                    estado, prazo);
            pedido.adicionarItem(itemModel);

            valorTotalProdutos = valorTotalProdutos.add(itemModel.getValorTotalSemImpostos());
            impostos = impostos.add(itemModel.getValorIpi()).add(itemModel.getValorSt());
            valorTotalBruto = valorTotalBruto.add(itemModel.getValorBruto());
        }

        pedido.setValorTotalProdutos(valorTotalProdutos);
        pedido.setImpostos(impostos);
        pedido.setValorTotal(valorTotalBruto);
    }

}