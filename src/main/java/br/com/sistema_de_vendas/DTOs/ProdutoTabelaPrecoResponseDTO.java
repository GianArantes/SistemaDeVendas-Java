package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.ProdutoTabelaPrecoModel;

public record ProdutoTabelaPrecoResponseDTO(
Long id,
Long produto,
String nomeProduto,
BigDecimal preco)
{

    public static ProdutoTabelaPrecoResponseDTO fromModel(ProdutoTabelaPrecoModel model) {
        return new ProdutoTabelaPrecoResponseDTO(
            model.getId(),
            model.getProduto().getId(),
            model.getProduto().getNome(),
            model.getPreco());
    }

}
