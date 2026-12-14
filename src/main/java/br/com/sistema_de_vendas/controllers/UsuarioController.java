/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.RedefinirSenhaInputDTO;
import br.com.sistema_de_vendas.dtos.UsuarioDTO;
import br.com.sistema_de_vendas.dtos.UsuarioResponseDTO;
import br.com.sistema_de_vendas.dtos.UsuarioSenhaInputDTO;
import br.com.sistema_de_vendas.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    /**
     * Cria um novo usuário com confirmação de e-mail obrigatória (status inicial
     * BLOQUEADO).
     */
    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioResponseDTO> cadastrarPublico(@Valid @RequestBody UsuarioDTO dto) {
        UsuarioResponseDTO criado = UsuarioResponseDTO.fromModel(
                usuarioService.criarUsuario(dto, true));
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * Cadastro gerencial: permite criar usuário respeitando o status informado no
     * DTO.
     */
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrarGerencial(@Valid @RequestBody UsuarioDTO dto) {
        UsuarioResponseDTO criado = UsuarioResponseDTO.fromModel(
                usuarioService.criarUsuario(dto, false));
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /**
     * Lista todos os usuários registrados.
     */
    @GetMapping("/listar")
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
        List<UsuarioResponseDTO> usuarios = usuarioService.listar()
                .stream()
                .map(UsuarioResponseDTO::fromModel)
                .toList();
        return ResponseEntity.ok(usuarios);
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
    public ResponseEntity<UsuarioResponseDTO> atualizarUsuario(
            @PathVariable UUID id,
            @Valid @RequestBody UsuarioDTO usuarioDto) {
        return usuarioService.atualizar(id, usuarioDto)
                .map(UsuarioResponseDTO::fromModel)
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

    /**
     * Valida o token de ativação de conta e libera o usuário (status ATIVO).
     */
    @PostMapping("/validar-token")
    public ResponseEntity<Void> validarTokenNovoUsuario(@RequestParam String token) {
        usuarioService.validarTokenNovoUsuario(token);
        return ResponseEntity.noContent().build();
    }

    /**
     * Dispara o e-mail com o token de recuperação de senha para o e-mail informado.
     */
    @PostMapping("/esqueci-senha")
    public ResponseEntity<Void> esqueciSenha(@RequestParam String email) {
        usuarioService.esqueciSenha(email);
        return ResponseEntity.noContent().build();
    }

    /**
     * Redefine a senha do usuário a partir do token de recuperação.
     */
    @PostMapping("/redefinir-senha")
    public ResponseEntity<Void> redefinirSenha(@Valid @RequestBody RedefinirSenhaInputDTO dto) {
        usuarioService.redefinirSenha(dto);
        return ResponseEntity.noContent().build();
    }

    /**
     * Altera a senha do usuário após validar a senha antiga e a confirmação da nova
     * senha.
     */
    @PostMapping("/alterar-senha")
    public ResponseEntity<Void> alterarSenha(@Valid @RequestBody UsuarioSenhaInputDTO dto) {
        usuarioService.validarSenhaAntiga(dto);
        return ResponseEntity.noContent().build();
    }

    /**
     * Bloqueia um usuário pelo seu identificador.
     */
    @PostMapping("/bloquear/{id}")
    public ResponseEntity<Void> bloquear(@PathVariable UUID id) {
        usuarioService.bloquearUsuario(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Reenvia um novo token de ativação para o e-mail de um usuário ainda não
     * ativo.
     */
    @PostMapping("/reenviar-token")
    public ResponseEntity<Void> reenviarTokenAtivacao(@RequestParam String email) {
        usuarioService.reenviarTokenAtivacao(email);
        return ResponseEntity.noContent().build();
    }

}