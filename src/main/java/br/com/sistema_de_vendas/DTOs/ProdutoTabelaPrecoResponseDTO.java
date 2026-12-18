package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.ProdutoTabelaPrecoModel;

/**
 * Classe ProdutoTabelaPrecoResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ProdutoTabelaPrecoResponseDTO(
Long id,
Long produto,
String nomeProduto,
BigDecimal preco)
{

    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static ProdutoTabelaPrecoResponseDTO fromModel(ProdutoTabelaPrecoModel model) {
        return new ProdutoTabelaPrecoResponseDTO(
            model.getId(),
            model.getProduto().getId(),
            model.getProduto().getNome(),
            model.getPreco());
    }

}

