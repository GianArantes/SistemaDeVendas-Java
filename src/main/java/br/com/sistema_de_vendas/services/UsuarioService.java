/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.UsuarioDTO;
import br.com.sistema_de_vendas.dtos.UsuarioSenhaInputDTO;
import br.com.sistema_de_vendas.models.TokenModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.UsuarioRole;
import br.com.sistema_de_vendas.models.Enum.UsuarioStatus;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import br.com.sistema_de_vendas.security.GeradorTokenService;
import br.com.sistema_de_vendas.security.TokenDTO;
import static br.com.sistema_de_vendas.services.ValidationUtils.*;

@Service

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;
    private final GeradorTokenService geradorTokenService;
    private final String frontendUrl;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            EmailService emailService,
            GeradorTokenService geradorTokenService,
            @Value("${app.frontend.url}") String frontendUrl) {
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
        this.geradorTokenService = geradorTokenService;
        this.frontendUrl = frontendUrl;
    }

    public void validarSenhaAntiga(UsuarioSenhaInputDTO dto) {
        UsuarioModel usuario = usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));
        if (!validaSenhaCadastrada(dto.senhaAntiga(), usuario)) {
            throw new BusinessException("Senha antiga incorreta");
        }

        if (!validarSenhaNova(dto.senhaNova(), dto.confirmaSenhaNova())) {
            throw new BusinessException("Senhas não coincidem");
        }
        usuario.setSenha(dto.senhaNova());
        usuarioRepository.save(usuario);
    }

    public boolean validaSenhaCadastrada(String senhaAntiga, UsuarioModel usuario) {
        return senhaAntiga.equals(usuario.getSenha());
    }

    public boolean validarSenhaNova(String senhaNova, String confirmaSenhaNova) {
        if (senhaNova != null && senhaNova.equals(confirmaSenhaNova)) {
            return true;
        }
        return false;
    }

    @Transactional
    public UsuarioModel criarUsuario(UsuarioDTO dto, boolean exigirConfirmacaoEmail) {
        validarCamposComuns(dto);
        validarEmailDisponivelParaCadastro(dto.email());

        UsuarioRole roleEnum = parseRole(dto.role());
        UsuarioStatus statusInicial = exigirConfirmacaoEmail
                ? UsuarioStatus.BLOQUEADO
                : resolverStatusNaCriacao(dto.status());

        UsuarioModel novoUsuario = new UsuarioModel();
        aplicarDados(novoUsuario, dto, roleEnum, statusInicial);
        novoUsuario.setStatus(statusInicial);

        if (statusInicial == UsuarioStatus.BLOQUEADO) {
            TokenDTO tokenGerado = geradorTokenService.gerarToken();
            TokenModel token = new TokenModel();
            token.setToken(tokenGerado.token());
            token.setExpiraEm(tokenGerado.expiraEm());
            token.setUsado(false);
            novoUsuario.setToken(token);
        }

        UsuarioModel salvo = usuarioRepository.save(novoUsuario);

        if (salvo.getToken() != null) {
            enviarConfirmacaoCadastro(salvo.getEmail(), salvo.getApelido(), salvo.getToken().getToken());
        }

        return salvo;
    }

    @Transactional(readOnly = true)
    public List<UsuarioModel> listar() {
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioModel> buscarPorId(UUID id) {
        return usuarioRepository.findById(id);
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
            return UsuarioStatus.BLOQUEADO;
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

    public void enviarConfirmacaoCadastro(String emailDestino, String nomeUsuario, String token) {

        String linkValidacao = frontendUrl + "/validar-conta?token=" + token;
        String assunto = "Confirme seu cadastro";
        String html = """
                <p>Olá, %s.</p>
                <p>Clique no link abaixo para validar sua conta:</p>
                <p><a href="%s">Validar conta</a></p>
                """.formatted(nomeUsuario, linkValidacao);

        emailService.enviarHtml(emailDestino, assunto, html);
    }

    public void enviarRecuperacaoSenha(String emailDestino, String token) {
        String linkReset = frontendUrl + "/redefinir-senha?token=" + token;
        String assunto = "Recuperação de senha";
        String html = """
                <p>Recebemos uma solicitação para redefinir sua senha.</p>
                <p>Acesse o link a seguir (válido por tempo limitado):</p>
                <p><a href="%s">Redefinir senha</a></p>
                <p>Se você não solicitou essa alteração, ignore este e-mail.</p>
                """.formatted(linkReset);

        emailService.enviarHtml(emailDestino, assunto, html);
    }

    @Transactional
    public void validarTokenNovoUsuario(String token) {
        UsuarioModel usuario = usuarioRepository.buscarUsuarioPorToken(token)
                .orElseThrow(() -> new BusinessException("Token ou usuário não encontrado"));

        TokenModel tokenModel = usuario.getToken();
        if (tokenModel == null || tokenModel.isUsado() || Instant.now().isAfter(tokenModel.getExpiraEm())) {
            throw new BusinessException("Token inválido, expirado ou já utilizado");
        }

        tokenModel.setUsado(true);
        usuario.setStatus(UsuarioStatus.ATIVO);
        usuarioRepository.save(usuario);
    }

}