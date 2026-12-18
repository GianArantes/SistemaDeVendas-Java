package br.com.sistema_de_vendas.dtos;

import java.util.UUID;

import br.com.sistema_de_vendas.models.EnderecoModel;

/**
 * Classe EnderecoResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record EnderecoResponseDTO(
    UUID id,
    String logradouro,
    String numero,
    String complemento,
    String cep,
    String bairro,
    String cidade,
    String estado
) {
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static EnderecoResponseDTO fromModel(EnderecoModel model) {
        return new EnderecoResponseDTO(
                model.getId(),
                model.getLogradouro(),
                model.getNumero(),
                model.getComplemento(),
                model.getCep(),
                model.getBairro(),
                model.getCidade(),
                model.getEstado()
        );
    }

}

