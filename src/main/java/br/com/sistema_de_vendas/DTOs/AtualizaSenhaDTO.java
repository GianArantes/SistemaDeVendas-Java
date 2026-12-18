package br.com.sistema_de_vendas.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * Classe AtualizaSenhaDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record AtualizaSenhaDTO(

        @NotBlank(message = "Digite a senha atual.") String senhaAntiga,
        @NotBlank(message = "Digite a nova senha.") String novaSenha,
        @NotBlank(message = "Confirme a nova senha.") String confirmaNovaSenha) {

}

