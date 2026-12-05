/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.DTOs.UsuarioDTO;
import br.com.sistema_de_vendas.DTOs.UsuarioResponseDTO;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.UsuarioRole;
import br.com.sistema_de_vendas.models.Enum.UsuarioStatus;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Transactional
    public UsuarioModel cadastrar(UsuarioDTO dto) {
        validarCamposComuns(dto);
        validarEmailDisponivelParaCadastro(dto.email());

        UsuarioStatus statusEnum = resolverStatusNaCriacao(dto.status());
        UsuarioRole roleEnum = parseRole(dto.role());

        UsuarioModel novoUsuario = new UsuarioModel();
        aplicarDados(novoUsuario, dto, roleEnum, statusEnum);

        return usuarioRepository.save(novoUsuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAll()
        .stream()
        .map(UsuarioResponseDTO::fromModel)
        .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioResponseDTO> buscarPorId(UUID id) {
        return usuarioRepository.findById(id).map(UsuarioResponseDTO::fromModel);
    }

    @Transactional
    public Optional<UsuarioModel> atualizar(UUID id, UsuarioDTO dto) {
        validarCamposComuns(dto);
        assertNotBlank(dto.status(), "status");
        assertValidEnum(dto.status().trim().toUpperCase(), UsuarioStatus.class, "status");

        return usuarioRepository.findById(id)
                .map(usuarioExistente -> {
                    validarEmailDisponivelParaAtualizacao(usuarioExistente, dto.email());
                    UsuarioRole roleEnum = parseRole(dto.role());
                    UsuarioStatus statusEnum = parseStatus(dto.status());

                    aplicarDados(usuarioExistente, dto, roleEnum, statusEnum);
                    return usuarioRepository.save(usuarioExistente);
                });
    }

    @Transactional
    public boolean deletar(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            return false;
        }
        usuarioRepository.deleteById(id);
        return true;
    }

    /**
     * Valida campos obrigatórios e formatos comuns a criação e atualização.
     */
    public void validate(UsuarioDTO dto) {
        validarCamposComuns(dto);
        assertNotBlank(dto.status(), "status");
        assertValidEnum(dto.status().trim().toUpperCase(), UsuarioStatus.class, "status");
    }

    private void validarCamposComuns(UsuarioDTO dto) {
        assertNotBlank(dto.nomeCompleto(), "nomeCompleto");
        assertNotBlank(dto.apelido(), "apelido");
        assertNotBlank(dto.email(), "email");
        assertEmail(dto.email().trim(), "email");
        assertNotBlank(dto.senha(), "senha");
        assertMinLength(dto.senha(), 6, "senha");
        assertNotBlank(dto.telefone(), "telefone");
        assertNotBlank(dto.role(), "role");
        assertValidEnum(dto.role().trim().toUpperCase(), UsuarioRole.class, "role");
    }

    private void validarEmailDisponivelParaCadastro(String email) {
        if (usuarioRepository.existsByEmail(email.trim())) {
            throw new BusinessException("Email já cadastrado");
        }
    }

    private void validarEmailDisponivelParaAtualizacao(UsuarioModel usuarioExistente, String novoEmail) {
        String emailNormalizado = novoEmail.trim();
        boolean mudouEmail = !emailNormalizado.equalsIgnoreCase(usuarioExistente.getEmail());
        if (mudouEmail && usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new BusinessException("Email já cadastrado");
        }
    }

    private UsuarioStatus resolverStatusNaCriacao(String status) {
        if (status == null || status.isBlank()) {
            return UsuarioStatus.ATIVO;
        }
        String normalizado = status.trim().toUpperCase();
        assertValidEnum(normalizado, UsuarioStatus.class, "status");
        return UsuarioStatus.valueOf(normalizado);
    }

    private UsuarioRole parseRole(String role) {
        return UsuarioRole.valueOf(role.trim().toUpperCase());
    }

    private UsuarioStatus parseStatus(String status) {
        return UsuarioStatus.valueOf(status.trim().toUpperCase());
    }

    private void aplicarDados(UsuarioModel destino, UsuarioDTO dto, UsuarioRole role, UsuarioStatus status) {
        destino.setNomeCompleto(dto.nomeCompleto().trim());
        destino.setApelido(dto.apelido().trim());
        destino.setEmail(dto.email().trim());
        destino.setSenha(dto.senha());
        destino.setTelefone(dto.telefone().trim());
        destino.setRole(role);
        destino.setStatus(status);
    }
}