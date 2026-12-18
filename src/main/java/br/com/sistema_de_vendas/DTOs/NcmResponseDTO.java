package br.com.sistema_de_vendas.dtos;

import java.util.UUID;
import br.com.sistema_de_vendas.models.NcmModel;

/**
 * Classe NcmResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record NcmResponseDTO(
        UUID id,
        String codigo,
        String descricao
) {

/**
 * Executa a responsabilidade de fromModel.
 *
 * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
 * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
 * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
 * antes de considerar o cenário concluído.
 */
public static NcmResponseDTO fromModel(NcmModel ncm) {
    return new NcmResponseDTO(
            ncm.getId(),
            ncm.getCodigo(),
            ncm.getDescricao()
    );
}

}