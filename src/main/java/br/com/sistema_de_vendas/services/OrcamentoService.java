package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.DTOs.OrcamentoDTO;
import br.com.sistema_de_vendas.DTOs.OrcamentoItemDTO;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.OrcamentoItemModel;
import br.com.sistema_de_vendas.models.OrcamentoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.repositories.OrcamentoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrcamentoService {

    private final TabelaPrecoService tabelaPrecoService;
    private final UsuarioService usuarioService;
    private final OrcamentoItemService orcamentoItemService;
    private final OrcamentoRepository orcamentoRepository;

    @Transactional
    public OrcamentoModel cadastrar(OrcamentoDTO dto) {
        validarItens(dto.itens());

        OrcamentoModel orcamento = new OrcamentoModel();
        aplicarDadosCabecalhoETotais(orcamento, dto);

        return orcamentoRepository.save(orcamento);
    }

    @Transactional
    public OrcamentoModel atualizar(Long id, OrcamentoDTO dto) {
        validarItens(dto.itens());

        OrcamentoModel orcamento = buscarPorId(id);
        orcamento.getItens().clear();
        aplicarDadosCabecalhoETotais(orcamento, dto);

        return orcamentoRepository.save(orcamento);
    }

    @Transactional(readOnly = true)
    public OrcamentoModel buscarPorId(Long id) {
        return orcamentoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Orçamento não encontrado"));
    }

    @Transactional(readOnly = true)
    public List<OrcamentoModel> listar() {
        return orcamentoRepository.findAll();
    }

    @Transactional
    public boolean deletar(Long id) {
        if (!orcamentoRepository.existsById(id)) {
            return false;
        }
        orcamentoRepository.deleteById(id);
        return true;
    }

    private void validarItens(List<OrcamentoItemDTO> itens) {
        if (itens == null || itens.isEmpty()) {
            throw new BusinessException("O orçamento deve conter ao menos um item");
        }
    }

    private void aplicarDadosCabecalhoETotais(OrcamentoModel orcamento, OrcamentoDTO dto) {
        UsuarioModel vendedor = usuarioService.buscarPorId(dto.vendedorId())
                .orElseThrow(() -> new BusinessException("Vendedor não encontrado"));

        TabelaPrecoModel tabelaPreco = tabelaPrecoService.buscarPorId(dto.tabelaPreco())
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrada"));

        orcamento.setEstado(dto.estado());
        orcamento.setDesconto(dto.desconto());
        orcamento.setVendedor(vendedor);
        orcamento.setTabelaPreco(tabelaPreco);
        orcamento.setDesconto(dto.desconto());

        BigDecimal valorTotalProdutos = BigDecimal.ZERO;
        BigDecimal impostos = BigDecimal.ZERO;
        BigDecimal valorTotalBruto = BigDecimal.ZERO;

        for (OrcamentoItemDTO itemDto : dto.itens()) {
            OrcamentoItemModel itemModel = orcamentoItemService.montarItem(dto.desconto(), itemDto, tabelaPreco, dto.estado());
            orcamento.adicionarItem(itemModel);

            valorTotalProdutos = valorTotalProdutos.add(itemModel.getValorTotalSemImpostos());
            impostos = impostos.add(itemModel.getValorIpi()).add(itemModel.getValorSt());
            valorTotalBruto = valorTotalBruto.add(itemModel.getValorBruto());
        }

        orcamento.setValorTotalProdutos(valorTotalProdutos);
        orcamento.setImpostos(impostos);
        orcamento.setValorTotal(valorTotalBruto);
    }
}