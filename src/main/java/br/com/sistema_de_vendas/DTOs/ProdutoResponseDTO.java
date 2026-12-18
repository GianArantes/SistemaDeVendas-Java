package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.sistema_de_vendas.models.ProdutoModel;

/**
 * Classe ProdutoResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ProdutoResponseDTO(
        Long id,
        String refNf,
        String nome,
        BigDecimal ipi,
        BigDecimal peso,
        Long categoriaId,
        Long litragemId,
        Integer qtdPorEmbalagem,
        UUID ncmId) {
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static ProdutoResponseDTO fromModel(ProdutoModel produto) {
        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getRefNf(),
                produto.getNome(),
                produto.getIpi(),
                produto.getPeso(),
                produto.getCategoria().getId(),
                produto.getLitragem().getId(),
                produto.getQtdPorEmbalagem(),
                produto.getNcm().getId());

    }
}

