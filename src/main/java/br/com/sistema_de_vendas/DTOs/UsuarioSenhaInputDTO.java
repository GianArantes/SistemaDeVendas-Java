package br.com.sistema_de_vendas.dtos;

import java.util.UUID;

/**
 * Classe UsuarioSenhaInputDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record UsuarioSenhaInputDTO
(
        UUID usuarioId,
        String senhaAntiga,
        String senhaNova,
        String confirmaSenhaNova

) {

}

