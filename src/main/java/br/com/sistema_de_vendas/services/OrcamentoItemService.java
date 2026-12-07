package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.DTOs.OrcamentoItemDTO;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.NcmEstadoModel;
import br.com.sistema_de_vendas.models.OrcamentoItemModel;
import br.com.sistema_de_vendas.models.ProdutoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrcamentoItemService {

    private final ProdutoService produtoService;
    private final TabelaPrecoService tabelaPrecoService;
    private final NcmEstadoService ncmEstadoService;

    @Transactional
    public OrcamentoItemModel cadastrar(OrcamentoItemDTO dto, TabelaPrecoModel tabela, String estado) {
        OrcamentoItemModel orcamentoItemModel = new OrcamentoItemModel();
        orcamentoItemModel.setQuantidade(dto.quantidade());
        ProdutoModel produto = produtoService.buscarPorId(dto.idProduto())
                .orElseThrow(() -> new BusinessException("Produto não encontrado"));
        orcamentoItemModel.setProduto(produto);
        orcamentoItemModel.setProdutoTabelaPreco(tabelaPrecoService.buscarItem(tabela, produto));

        // Converte quantidade
        BigDecimal quantidade = BigDecimal.valueOf(dto.quantidade());

        // Aplica o desconto no preço unitário
        BigDecimal precoUnitario = orcamentoItemModel.getProdutoTabelaPreco().getPreco();
        BigDecimal desconto = dto.desconto() != null ? dto.desconto() : BigDecimal.ZERO;
        desconto = desconto.divide(BigDecimal.valueOf(100));
        precoUnitario = precoUnitario.multiply(BigDecimal.ONE.subtract(desconto)).setScale(2, RoundingMode.HALF_UP);

        // Calcula o IPI
        BigDecimal ipiAliquota = produto.getIpi().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP);
        BigDecimal ipiValor = precoUnitario.multiply(ipiAliquota).multiply(quantidade).setScale(2,
                RoundingMode.HALF_UP);

        // Calcula a ST
        NcmEstadoModel ncmModeloEstado = ncmEstadoService.buscarAliquota(orcamentoItemModel.getProduto().getNcm(),
                estado);
        BigDecimal stAliquota = ncmModeloEstado.getAliquota().divide(BigDecimal.valueOf(100), 6, RoundingMode.HALF_UP);
        BigDecimal stValor = precoUnitario.multiply(quantidade).multiply(stAliquota)
                .setScale(2, RoundingMode.HALF_UP);

        // Calcula o valor total
        BigDecimal valorTotalSImpostos = precoUnitario.multiply(quantidade).setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorBruto = valorTotalSImpostos.add(ipiValor).add(stValor);

        orcamentoItemModel.setPrecoUnitario(precoUnitario);
        orcamentoItemModel.setValorTotalSImpostos(valorTotalSImpostos);
        orcamentoItemModel.setValorIpi(ipiValor);
        orcamentoItemModel.setValorSt(stValor);
        orcamentoItemModel.setDescontoPercentual(desconto);
        orcamentoItemModel.setValorBruto(valorBruto);

        return orcamentoItemModel;

    }

}
