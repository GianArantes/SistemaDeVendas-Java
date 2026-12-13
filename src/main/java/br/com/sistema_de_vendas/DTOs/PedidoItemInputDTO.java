package br.com.sistema_de_vendas.dtos;

import br.com.sistema_de_vendas.models.PedidoItemModel;

public record PedidoItemInputDTO(

        Integer quantidade,
        Long idProduto

) {
    public static PedidoItemInputDTO fromModel(PedidoItemModel modelo) {

        return new PedidoItemInputDTO(
                modelo.getQuantidade(),
                modelo.getProduto().getId());

    }

}
