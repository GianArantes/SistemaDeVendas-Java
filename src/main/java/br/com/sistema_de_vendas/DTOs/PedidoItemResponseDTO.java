package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.PedidoItemModel;

/**
 * Classe PedidoItemResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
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
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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

