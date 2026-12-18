package br.com.sistema_de_vendas.dtos;

/**
 * Classe LoginDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record LoginDTO(
        String email,
        String senha
    ) {

}

