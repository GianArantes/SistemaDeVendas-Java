package br.com.sistema_de_vendas.DTOs;

public record UsuarioResponseDTO (
      
        String nomeCompleto,
        String apelido,
        String email,
        String telefone,
        String role,
        String status
){

public static UsuarioResponseDTO fromModel(br.com.sistema_de_vendas.models.UsuarioModel model) {
        return new UsuarioResponseDTO(
            model.getNomeCompleto(),
            model.getApelido(),
            model.getEmail(),
            model.getTelefone(),
            model.getRole().name(),
            model.getStatus().name()
        );
    }

}
