package br.com.sistema_de_vendas.dtos;

import br.com.sistema_de_vendas.models.PedidoItemModel;

/**
 * Classe PedidoItemInputDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record PedidoItemInputDTO(

        Integer quantidade,
        Long idProduto

) {
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static PedidoItemInputDTO fromModel(PedidoItemModel modelo) {

        return new PedidoItemInputDTO(
                modelo.getQuantidade(),
                modelo.getProduto().getId());

    }

}

