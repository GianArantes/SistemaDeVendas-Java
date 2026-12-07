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
        if (dto.itens() == null || dto.itens().isEmpty()) {
            throw new BusinessException("O orçamento deve conter ao menos um item");
        }
        OrcamentoModel orcamentoModel = new OrcamentoModel();
        orcamentoModel.setEstado(dto.estado());
        orcamentoModel.setVendedor(usuarioService.buscarPorId(dto.vendedorId())
                .orElseThrow(() -> new BusinessException("Vendedor não encontrado")));
        orcamentoModel.setTabelaPreco(tabelaPrecoService.buscarPorId(dto.tabelaPreco())
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrado")));

        BigDecimal valorTotalProdutos = BigDecimal.ZERO;
        BigDecimal impostos = BigDecimal.ZERO;
        BigDecimal valorTotalBruto = BigDecimal.ZERO;

        for (OrcamentoItemDTO item : dto.itens()) {
            OrcamentoItemModel itemModel = orcamentoItemService.cadastrar(item, orcamentoModel.getTabelaPreco(),
                    dto.estado());
            orcamentoModel.adicionarItem(itemModel);
            valorTotalProdutos = valorTotalProdutos.add(itemModel.getValorTotalSImpostos());
            impostos = impostos.add(itemModel.getValorIpi()).add(itemModel.getValorSt());
            valorTotalBruto = valorTotalBruto.add(itemModel.getValorBruto());
        }
        orcamentoModel.setValorTotalProdutos(valorTotalProdutos);
        orcamentoModel.setImpostos(impostos);
        orcamentoModel.setValorTotal(valorTotalBruto);

        return orcamentoRepository.save(orcamentoModel);
    }

    @Transactional
    public OrcamentoModel atualizar(Long id, OrcamentoDTO dto) {
        if (dto.itens() == null || dto.itens().isEmpty()) {
            throw new BusinessException("O orçamento deve conter ao menos um item");
        }

        OrcamentoModel orcamentoModel = buscarPorId(id);

        orcamentoModel.setEstado(dto.estado());
        orcamentoModel.setVendedor(usuarioService.buscarPorId(dto.vendedorId())
                .orElseThrow(() -> new BusinessException("Vendedor não encontrado")));
        orcamentoModel.setTabelaPreco(tabelaPrecoService.buscarPorId(dto.tabelaPreco())
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrada")));

        orcamentoModel.getItens().clear();

        BigDecimal valorTotalProdutos = BigDecimal.ZERO;
        BigDecimal impostos = BigDecimal.ZERO;
        BigDecimal valorTotalBruto = BigDecimal.ZERO;

        for (OrcamentoItemDTO item : dto.itens()) {
            OrcamentoItemModel itemModel = orcamentoItemService.cadastrar(
                    item,
                    orcamentoModel.getTabelaPreco(),
                    dto.estado());
            orcamentoModel.adicionarItem(itemModel);

            valorTotalProdutos = valorTotalProdutos.add(itemModel.getValorTotalSImpostos());
            impostos = impostos.add(itemModel.getValorIpi()).add(itemModel.getValorSt());
            valorTotalBruto = valorTotalBruto.add(itemModel.getValorBruto());
        }

        orcamentoModel.setValorTotalProdutos(valorTotalProdutos);
        orcamentoModel.setImpostos(impostos);
        orcamentoModel.setValorTotal(valorTotalBruto);

        return orcamentoRepository.save(orcamentoModel);
    }

    @Transactional(readOnly = true)
    public OrcamentoModel buscarPorId(Long id) {
        return orcamentoRepository.findById(id).orElseThrow(() -> new BusinessException("Orçamento não encontrado"));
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

}