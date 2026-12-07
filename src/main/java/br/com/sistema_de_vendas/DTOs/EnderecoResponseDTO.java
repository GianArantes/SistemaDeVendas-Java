package br.com.sistema_de_vendas.DTOs;

import java.util.UUID;

import br.com.sistema_de_vendas.models.EnderecoModel;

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
