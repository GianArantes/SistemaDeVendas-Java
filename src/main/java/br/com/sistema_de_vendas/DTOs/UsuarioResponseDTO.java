package br.com.sistema_de_vendas.dtos;

import java.util.UUID;

/**
 * Classe UsuarioResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record UsuarioResponseDTO (

        UUID id,  
        String nomeCompleto,
        String apelido,
        String email,
        String telefone,
        String role,
        String status
){

/**
 * Executa a responsabilidade de fromModel.
 *
 * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
 * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
 * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
 * antes de considerar o cenário concluído.
 */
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

