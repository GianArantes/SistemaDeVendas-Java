package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.PedidoItemModel;

public record PedidoItemResponseDTO(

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
    public static PedidoItemResponseDTO fromModel(PedidoItemModel modelo) {

        return new PedidoItemResponseDTO(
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
