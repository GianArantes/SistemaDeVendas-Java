package br.com.sistema_de_vendas.dtos;

import java.util.UUID;

public record UsuarioResponseDTO (

        UUID id,  
        String nomeCompleto,
        String apelido,
        String email,
        String telefone,
        String role,
        String status
){

public static UsuarioResponseDTO fromModel(br.com.sistema_de_vendas.models.UsuarioModel model) {
        return new UsuarioResponseDTO(
            model.getId(),
            model.getNomeCompleto(),
            model.getApelido(),
            model.getEmail(),
            model.getTelefone(),
            model.getRole().name(),
            model.getStatus().name()
        );
    }

}
