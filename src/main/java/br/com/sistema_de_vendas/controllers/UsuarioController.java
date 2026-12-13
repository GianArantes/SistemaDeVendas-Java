/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.UsuarioDTO;
import br.com.sistema_de_vendas.dtos.UsuarioResponseDTO;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Cria um novo usuário se o e-mail não existir na base.
     */
    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioModel> cadastrarPublico(@RequestBody UsuarioDTO dto) {
        UsuarioModel criado = usuarioService.criarUsuario(dto, true);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // Cadastro gerencial: permite criar já ATIVO (proteger por role/autorização)
    @PostMapping
    public ResponseEntity<UsuarioModel> cadastrarGerencial(@RequestBody UsuarioDTO dto) {
        UsuarioModel criado = usuarioService.criarUsuario(dto, false);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * Lista todos os usuários registrados.
     */
    @GetMapping("/listar")
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
        return ResponseEntity.ok(
                usuarioService.listar()
                        .stream()
                        .map(UsuarioResponseDTO::fromModel)
                        .collect(Collectors.toList()));

    }

    /**
     * Busca usuário por identificador UUID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable UUID id) {

        UsuarioResponseDTO usuario = usuarioService.buscarPorId(id)
                .map(UsuarioResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        return ResponseEntity.ok(usuario);

    }

    /**
     * Atualiza os dados de um usuário existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioModel> atualizarUsuario(
            @PathVariable UUID id,
            @Valid @RequestBody UsuarioDTO usuarioDto) {
        return usuarioService.atualizar(id, usuarioDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Exclui um usuário pelo seu identificador.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable UUID id) {
        boolean removido = usuarioService.deletar(id);
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}