package br.com.sistema_de_vendas.dtos;

/**
 * Classe LoginResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record LoginResponseDTO(
    String token,
    UsuarioResponseDTO usuario

) { }