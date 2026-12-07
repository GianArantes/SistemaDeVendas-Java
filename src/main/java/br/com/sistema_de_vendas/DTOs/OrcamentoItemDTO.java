package br.com.sistema_de_vendas.DTOs;

import br.com.sistema_de_vendas.models.OrcamentoItemModel;

public record OrcamentoItemDTO(

        Integer quantidade,
        Long idProduto

) {
    public static OrcamentoItemDTO fromModel(OrcamentoItemModel modelo) {

        return new OrcamentoItemDTO(
                modelo.getQuantidade(),
                modelo.getProduto().getId());

    }

}
