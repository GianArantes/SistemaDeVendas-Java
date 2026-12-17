/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.Enum.UsuarioRole;
import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PastaService {

    private static final Set<UsuarioRole> PERFIS_GESTAO = Set.of(
            UsuarioRole.ROLE_ADMIN,
            UsuarioRole.ROLE_GESTAO
    );

    private final PastaRepository pastaRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public PastaModel criarPasta(String nome, String descricao, UUID criadorId) {
        if (nome == null || nome.isBlank()) {
            throw new BusinessException("Nome da pasta é obrigatório");
        }

        UsuarioModel criador = usuarioRepository.findById(criadorId)
                .orElseThrow(() -> new BusinessException("Usuário criador não encontrado"));

        PastaModel pasta = new PastaModel();
        pasta.setNome(nome.trim());
        pasta.setDescricao(descricao != null ? descricao.trim() : null);
        pasta.setAtiva(true);
        pasta.setCriador(criador);
        pasta.adicionarUsuario(criador);

        return pastaRepository.save(pasta);
    }

    @Transactional(readOnly = true)
    public List<PastaModel> listarPastasPorUsuario(UUID usuarioId) {
        UsuarioModel usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        if (PERFIS_GESTAO.contains(usuario.getRole())) {
            return pastaRepository.findAll();
        }

        return pastaRepository.findAllByCriador_Id(usuarioId);
    }

    @Transactional
    public PastaModel atribuirUsuario(Long pastaId, UUID usuarioAlvoId, UUID solicitanteId) {
        UsuarioModel solicitante = usuarioRepository.findById(solicitanteId)
                .orElseThrow(() -> new BusinessException("Usuário solicitante não encontrado"));

        if (!PERFIS_GESTAO.contains(solicitante.getRole())) {
            throw new BusinessException("Apenas perfis de gestão ou admin podem atribuir pastas");
        }

        PastaModel pasta = pastaRepository.findById(pastaId)
                .orElseThrow(() -> new BusinessException("Pasta não encontrada"));

        UsuarioModel usuarioAlvo = usuarioRepository.findById(usuarioAlvoId)
                .orElseThrow(() -> new BusinessException("Usuário alvo não encontrado"));

        pasta.adicionarUsuario(usuarioAlvo);
        return pastaRepository.save(pasta);
    }
}