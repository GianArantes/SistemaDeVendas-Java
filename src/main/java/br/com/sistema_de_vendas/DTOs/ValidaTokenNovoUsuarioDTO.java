package br.com.sistema_de_vendas.dtos;

/**
 * Classe ValidaTokenNovoUsuarioDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ValidaTokenNovoUsuarioDTO(
        String email,
        String token) {
}

