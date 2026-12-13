package br.com.sistema_de_vendas.dtos;

import java.util.UUID;

public record UsuarioSenhaInputDTO
(
        UUID usuarioId,
        String senhaAntiga,
        String senhaNova,
        String confirmaSenhaNova

) {

}
