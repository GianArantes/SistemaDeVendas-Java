package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.OrcamentoItemModel;

public record OrcamentoItemResponseDTO(

        Integer quantidade,
        Long idProduto,
        String nomeProduto,
        BigDecimal precoUnitario,
        BigDecimal valorTotalSemImpostos,
        BigDecimal ipiValor,
        BigDecimal stValor,
        BigDecimal valorBruto,
        BigDecimal custoUnitarioCliente

) {
    public static OrcamentoItemResponseDTO fromModel(OrcamentoItemModel modelo) {

        return new OrcamentoItemResponseDTO(
                modelo.getQuantidade(),
                modelo.getProduto().getId(),
                modelo.getProduto().getNome(),
                modelo.getPrecoUnitario(),
                modelo.getValorTotalSemImpostos(),
                modelo.getValorIpi(),
                modelo.getValorSt(),
                modelo.getValorBruto(),
                modelo.getCustoUnitarioCliente()
            );

    }

}
