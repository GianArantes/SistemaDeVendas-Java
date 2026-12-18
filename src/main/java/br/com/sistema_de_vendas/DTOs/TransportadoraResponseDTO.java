package br.com.sistema_de_vendas.dtos;

import br.com.sistema_de_vendas.models.TransportadoraModel;

/**
 * Classe TransportadoraResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record TransportadoraResponseDTO(
    Long id,
    String razaoSocial,
    String nomeFantasia,
    String cnpj,
    EnderecoResponseDTO endereco,
    String telefone
) {

    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static TransportadoraResponseDTO fromModel(TransportadoraModel model){
        return new TransportadoraResponseDTO(
            model.getId(),
            model.getRazaoSocial(),
            model.getNomeFantasia(),
            model.getCnpj(),
            EnderecoResponseDTO.fromModel(model.getEnderecoRegistro()),
            model.getTelefone()
        );
    }


}

