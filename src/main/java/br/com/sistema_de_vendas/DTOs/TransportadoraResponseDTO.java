package br.com.sistema_de_vendas.dtos;

import br.com.sistema_de_vendas.models.TransportadoraModel;

public record TransportadoraResponseDTO(
    Long id,
    String razaoSocial,
    String nomeFantasia,
    String cnpj,
    EnderecoResponseDTO endereco,
    String telefone
) {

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
