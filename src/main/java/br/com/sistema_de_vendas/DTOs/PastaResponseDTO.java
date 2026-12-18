/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.models.UsuarioModel;

/**
 * Classe PastaResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record PastaResponseDTO(
        Long id,
        String nome,
        String descricao,
        boolean ativa,
        UUID criadorId,
        String criadorNome,
        Set<UUID> usuarioIds
) {

    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static PastaResponseDTO fromModel(PastaModel pasta) {
        UUID criadorId = pasta.getCriador() != null ? pasta.getCriador().getId() : null;
        String criadorNome = resolverNomeUsuario(pasta.getCriador());
        Set<UUID> ids = pasta.getUsuarios() == null
                ? Set.of()
                : pasta.getUsuarios().stream()
                        .map(UsuarioModel::getId)
                        .collect(Collectors.toSet());

        return new PastaResponseDTO(
                pasta.getId(),
                pasta.getNome(),
                pasta.getDescricao(),
                pasta.isAtiva(),
                criadorId,
                criadorNome,
                ids
        );
    }

    /**
     * Executa a responsabilidade de resolverNomeUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static String resolverNomeUsuario(UsuarioModel usuario) {
        if (usuario == null) {
            return null;
        }
        return (usuario.getNomeCompleto() != null && !usuario.getNomeCompleto().isBlank())
                ? usuario.getNomeCompleto()
                : usuario.getApelido();
    }
}