package br.com.sistema_de_vendas.dtos;

/**
 * Classe RedefinirSenhaInputDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record RedefinirSenhaInputDTO(String token, String novaSenha, String confirmaSenhaNova) {

}

