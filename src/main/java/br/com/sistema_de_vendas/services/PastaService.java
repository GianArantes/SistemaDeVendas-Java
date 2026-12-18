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
/**
 * Classe PastaService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PastaService {

    /**
     * Executa a responsabilidade de of.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Set<UsuarioRole> PERFIS_GESTAO = Set.of(
            UsuarioRole.ROLE_ADMIN,
            UsuarioRole.ROLE_GESTAO
    );

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PastaRepository pastaRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final UsuarioRepository usuarioRepository;

    @Transactional
    /**
     * Executa a responsabilidade de criarPasta.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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
    /**
     * Executa a responsabilidade de listarPastasPorUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<PastaModel> listarPastasPorUsuario(UUID usuarioId) {
        UsuarioModel usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        if (PERFIS_GESTAO.contains(usuario.getRole())) {
            return pastaRepository.findAll();
        }

        return pastaRepository.findAllByCriador_Id(usuarioId);
    }

    @Transactional
    /**
     * Executa a responsabilidade de atribuirUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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