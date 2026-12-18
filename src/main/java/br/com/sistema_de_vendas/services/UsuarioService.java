/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.AtualizaSenhaDTO;
import br.com.sistema_de_vendas.dtos.RedefinirSenhaInputDTO;
import br.com.sistema_de_vendas.dtos.UsuarioDTO;
import br.com.sistema_de_vendas.dtos.UsuarioResponseDTO;
import br.com.sistema_de_vendas.dtos.UsuarioSenhaInputDTO;
import br.com.sistema_de_vendas.models.TokenModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.UsuarioRole;
import br.com.sistema_de_vendas.models.Enum.UsuarioStatus;
import br.com.sistema_de_vendas.repositories.PedidoRepository;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import br.com.sistema_de_vendas.security.TokenService;
import br.com.sistema_de_vendas.security.TokenDTO;
import static br.com.sistema_de_vendas.services.ValidationUtils.*;

@Service
/**
 * Classe UsuarioService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class UsuarioService {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final UsuarioRepository usuarioRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final EmailService emailService;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final TokenService tokenService;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final String frontendUrl;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PedidoRepository pedidoRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Executa a responsabilidade de UsuarioService.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public UsuarioService(
            UsuarioRepository usuarioRepository,
            EmailService emailService,
            TokenService tokenService,
            BCryptPasswordEncoder passwordEncoder,
            @Value("${app.frontend.url}") String frontendUrl,
            PedidoRepository pedidoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
        this.tokenService = tokenService;
        this.frontendUrl = frontendUrl;
        this.pedidoRepository = pedidoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    /**
     * Executa a responsabilidade de validarSenhaAntiga.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void validarSenhaAntiga(UsuarioSenhaInputDTO dto) {
        if (dto == null || dto.usuarioId() == null) {
            throw new BusinessException("Usuário não informado");
        }
        assertNotBlank(dto.senhaAntiga(), "senhaAntiga");
        assertNotBlank(dto.senhaNova(), "senhaNova");
        assertMinLength(dto.senhaNova(), 6, "senhaNova");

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

    /**
     * Executa a responsabilidade de validaSenhaCadastrada.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public boolean validaSenhaCadastrada(String senhaAntiga, UsuarioModel usuario) {
        if (senhaAntiga == null || usuario == null || usuario.getSenha() == null) {
            return false;
        }

        return passwordEncoder.matches(senhaAntiga, usuario.getSenha());
    }

    /**
     * Executa a responsabilidade de validarSenhaNova.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public boolean validarSenhaNova(String senhaNova, String confirmaSenhaNova) {
        return senhaNova != null && senhaNova.equals(confirmaSenhaNova);
    }

    @Transactional
    /**
     * Executa a responsabilidade de criarUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public UsuarioModel criarUsuario(UsuarioDTO dto, boolean exigirConfirmacaoEmail) {
        validarCamposComuns(dto);
        assertNotBlank(dto.senha(), "senha");
        assertMinLength(dto.senha(), 6, "senha");
        validarEmailDisponivelParaCadastro(dto.email());

        UsuarioRole roleEnum = resolverRoleNaCriacao(dto.role());

        UsuarioStatus statusInicial = exigirConfirmacaoEmail
                ? UsuarioStatus.BLOQUEADO
                : resolverStatusNaCriacao(dto.status());

        UsuarioModel novoUsuario = new UsuarioModel();
        aplicarDados(novoUsuario, dto, roleEnum, statusInicial, passwordEncoder.encode(dto.senha()));
        novoUsuario.setStatus(statusInicial);

        if (statusInicial == UsuarioStatus.BLOQUEADO) {
            novoUsuario.setToken(criarNovoToken(novoUsuario));
        }

        UsuarioModel salvo = usuarioRepository.save(novoUsuario);

        if (salvo.getToken() != null) {
            enviarConfirmacaoCadastro(salvo.getEmail().trim(), salvo.getApelido().trim(), salvo.getToken().getToken());
        }

        return salvo;
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de listar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<UsuarioModel> listar() {
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de buscarPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<UsuarioModel> buscarPorId(UUID id) {
        return usuarioRepository.findById(id);
    }

    @Transactional
    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<UsuarioModel> atualizar(UUID id, UsuarioDTO dto) {
        validarCamposComuns(dto);
        assertNotBlank(dto.status(), "status");
        assertValidEnum(dto.status().trim().toUpperCase(), UsuarioStatus.class, "status");

        return usuarioRepository.findById(id)
                .map(usuarioExistente -> {
                    validarEmailDisponivelParaAtualizacao(usuarioExistente, dto.email());
                    UsuarioRole roleEnum = parseRole(dto.role());
                    UsuarioStatus statusEnum = parseStatus(dto.status());

                    String senhaParaAplicar = (dto.senha() != null && !dto.senha().isBlank())
                            ? dto.senha()
                            : usuarioExistente.getSenha();

                    if (dto.senha() != null && !dto.senha().isBlank()) {
                        assertMinLength(dto.senha(), 6, "senha");
                    }

                    aplicarDados(usuarioExistente, dto, roleEnum, statusEnum, senhaParaAplicar);
                    return usuarioRepository.save(usuarioExistente);
                });
    }

    @Transactional
    /**
     * Executa a responsabilidade de deletar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public boolean deletar(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            return false;
        }
        apagarPedidosUsuario(id);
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

    /**
     * Executa a responsabilidade de validarCamposComuns.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private void validarCamposComuns(UsuarioDTO dto) {
        if (dto == null) {
            throw new BusinessException("Dados do usuário não informados");
        }
        assertNotBlank(dto.nomeCompleto(), "nomeCompleto");
        assertNotBlank(dto.apelido(), "apelido");
        assertNotBlank(dto.email(), "email");
        assertEmail(dto.email().trim(), "email");
        assertNotBlank(dto.telefone(), "telefone");
    }

    /**
     * Executa a responsabilidade de validarEmailDisponivelParaCadastro.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private void validarEmailDisponivelParaCadastro(String email) {
        if (usuarioRepository.existsByEmail(email.trim())) {
            throw new BusinessException("Email já cadastrado");
        }
    }

    /**
     * Executa a responsabilidade de validarEmailDisponivelParaAtualizacao.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private void validarEmailDisponivelParaAtualizacao(UsuarioModel usuarioExistente, String novoEmail) {
        String emailNormalizado = novoEmail.trim();
        boolean mudouEmail = !emailNormalizado.equalsIgnoreCase(usuarioExistente.getEmail());
        if (mudouEmail && usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new BusinessException("Email já cadastrado");
        }
    }

    /**
     * Executa a responsabilidade de resolverRoleNaCriacao.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private UsuarioRole resolverRoleNaCriacao(String role) {
        if (role == null || role.isBlank()) {
            return UsuarioRole.ROLE_REPRESENTANTE;
        }
        String normalizado = role.trim().toUpperCase();
        assertValidEnum(normalizado, UsuarioRole.class, "role");
        return UsuarioRole.valueOf(normalizado);
    }

    /**
     * Executa a responsabilidade de resolverStatusNaCriacao.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private UsuarioStatus resolverStatusNaCriacao(String status) {
        if (status == null || status.isBlank()) {
            return UsuarioStatus.BLOQUEADO;
        }
        String normalizado = status.trim().toUpperCase();
        assertValidEnum(normalizado, UsuarioStatus.class, "status");
        return UsuarioStatus.valueOf(normalizado);
    }

    /**
     * Executa a responsabilidade de parseRole.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private UsuarioRole parseRole(String role) {
        return UsuarioRole.valueOf(role.trim().toUpperCase());
    }

    /**
     * Executa a responsabilidade de parseStatus.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private UsuarioStatus parseStatus(String status) {
        return UsuarioStatus.valueOf(status.trim().toUpperCase());
    }

    /**
     * Executa a responsabilidade de aplicarDados.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private void aplicarDados(
            UsuarioModel destino,
            UsuarioDTO dto,
            UsuarioRole role,
            UsuarioStatus status,
            String senha) {
        destino.setNomeCompleto(dto.nomeCompleto().trim());
        destino.setApelido(dto.apelido().trim());
        destino.setEmail(dto.email().trim());
        destino.setSenha(senha);
        destino.setTelefone(dto.telefone().trim());
        destino.setRole(role);
        destino.setStatus(status);
    }

    /**
     * Executa a responsabilidade de enviarConfirmacaoCadastro.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void enviarConfirmacaoCadastro(String emailDestino, String nomeUsuario, String token) {
        String linkValidacao = frontendUrl + "/validar-conta?token=" + token;
        String assunto = "Confirme seu cadastro";
        String html = """
                <p>Olá, %s.</p>
                <p>Clique no link abaixo para validar sua conta:</p>
                <p><a href="%s">Validar conta</a></p>
                <p>Caso o link não funcione, informe o token manualmente: <strong>%s</strong></p>
                <p>Este token expira em 15 minutos.</p>
                """.formatted(nomeUsuario, linkValidacao, token);

        emailService.enviarHtml(emailDestino, assunto, html);
    }

    /**
     * Executa a responsabilidade de enviarRecuperacaoSenha.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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
    /**
     * Executa a responsabilidade de validarTokenNovoUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void validarTokenNovoUsuario(String token) {
        assertNotBlank(token, "token");

        UsuarioModel usuario = usuarioRepository.buscarUsuarioPorToken(token)
                .orElseThrow(() -> new BusinessException("Token ou usuário não encontrado"));

        TokenModel tokenModel = usuario.getToken();
        if (tokenModel == null) {
            throw new BusinessException("Token inválido");
        }
        if (tokenModel.isUsado()) {
            throw new BusinessException("Token já utilizado");
        }
        if (tokenModel.getExpiraEm() == null || Instant.now().isAfter(tokenModel.getExpiraEm())) {
            throw new BusinessException("Token expirado");
        }

        tokenModel.setUsado(true);
        usuario.setStatus(UsuarioStatus.ATIVO);
        usuarioRepository.save(usuario);
    }

    @Transactional
    /**
     * Executa a responsabilidade de esqueciSenha.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void esqueciSenha(String email) {
        assertNotBlank(email, "email");
        String emailNormalizado = email.trim();

        UsuarioModel usuario = usuarioRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new BusinessException("Email não cadastrado"));

        TokenModel novoToken = criarNovoToken(usuario);
        usuario.setToken(novoToken);

        usuarioRepository.save(usuario);

        enviarRecuperacaoSenha(usuario.getEmail(), novoToken.getToken());
    }

    @Transactional
    /**
     * Executa a responsabilidade de redefinirSenha.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void redefinirSenha(RedefinirSenhaInputDTO dto) {
        if (dto == null) {
            throw new BusinessException("Dados para redefinição de senha não informados");
        }
        assertNotBlank(dto.token(), "token");
        assertNotBlank(dto.novaSenha(), "novaSenha");
        assertMinLength(dto.novaSenha(), 6, "novaSenha");

        String token = dto.token();
        String novaSenha = dto.novaSenha();
        String confirmaSenhaNova = dto.confirmaSenhaNova();

        if (!validarSenhaNova(novaSenha, confirmaSenhaNova)) {
            throw new BusinessException("Senhas não coincidem");
        }

        UsuarioModel usuario = usuarioRepository.buscarUsuarioPorToken(token)
                .orElseThrow(() -> new BusinessException("Token ou usuário não encontrado"));

        TokenModel tokenRecuperacao = usuario.getToken();
        if (tokenRecuperacao == null) {
            throw new BusinessException("Token inválido");
        }
        if (tokenRecuperacao.isUsado()) {
            throw new BusinessException("Token já utilizado");
        }
        if (tokenRecuperacao.getExpiraEm() == null || Instant.now().isAfter(tokenRecuperacao.getExpiraEm())) {
            throw new BusinessException("Token expirado");
        }

        usuario.setSenha(passwordEncoder.encode(novaSenha));
        tokenRecuperacao.setUsado(true);
        usuarioRepository.save(usuario);
    }

    @Transactional
    /**
     * Executa a responsabilidade de apagarPedidosUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void apagarPedidosUsuario(UUID usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new BusinessException("Usuário não encontrado");
        }

        pedidoRepository.deleteAllByVendedorId(usuarioId); // ou buscar e remover via repositório
    }

    /**
     * Executa a responsabilidade de bloquearUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void bloquearUsuario(UUID usuarioId) {
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new BusinessException("Usuário não encontrado");
        }

        UsuarioModel usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));
        usuario.setStatus(UsuarioStatus.BLOQUEADO);
        usuarioRepository.save(usuario);
    }

    /**
     * Executa a responsabilidade de criarNovoToken.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private TokenModel criarNovoToken(UsuarioModel usuario) {
        TokenDTO tokenGerado = tokenService.gerarTokenAtivacaoUsuarioOuSenha();
        TokenModel token = new TokenModel();
        token.setToken(tokenGerado.token());
        token.setExpiraEm(tokenGerado.expiraEm());
        token.setUsado(false);
        token.setUsuario(usuario); // garante o preenchimento de usuario_id
        return token;
    }

    @Transactional
    /**
     * Executa a responsabilidade de reenviarTokenAtivacao.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void reenviarTokenAtivacao(String email) {
        assertNotBlank(email, "email");
        String emailNormalizado = email.trim();

        UsuarioModel usuario = usuarioRepository.findByEmail(emailNormalizado)
                .orElseThrow(() -> new BusinessException("Email não cadastrado"));

        if (usuario.getStatus() == UsuarioStatus.ATIVO) {
            throw new BusinessException("Usuário já está ativo");
        }

        TokenModel novoToken = criarNovoToken(usuario);
        usuario.setToken(novoToken);

        UsuarioModel salvo = usuarioRepository.save(usuario);

        enviarConfirmacaoCadastro(
                salvo.getEmail().trim(),
                salvo.getApelido().trim(),
                salvo.getToken().getToken());
    }

    /**
     * Executa a responsabilidade de alterarSenha.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public UsuarioResponseDTO alterarSenha(AtualizaSenhaDTO dto) {
        /*
         * Raciocínio: obtém o usuário autenticado pelo principal do SecurityContext,
         * valida a senha antiga, delega a nova senha ao método de atualização e monta
         * a resposta.
         */
        // 1. Recupera o email logado pelo Token
        var email = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        UsuarioModel usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("Erro ao obter o usuário logado pelo email"));

        // 2. Verifica se a senha antiga é a correta

        if (!passwordEncoder.matches(dto.senhaAntiga(), usuario.getSenha())) {
            throw new BusinessException("A senha antiga não confere com a senha registrada.");
        }

        // 3. Chama o método de atualização de senha no Pessoa Service.
        atualizaSenha(usuario, dto.novaSenha(), dto.confirmaNovaSenha());

    
        return UsuarioResponseDTO.fromModel(usuario);
    }

    /**
     * Executa a responsabilidade de validarSenha.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<String> validarSenha(String senha) {
        List<String> erros = new ArrayList<>();

        if (senha == null || senha.length() < 6) {
            erros.add("A senha deve ter pelo menos 6 caracteres.");
        }
        if (!senha.matches(".*[A-Z].*")) {
            erros.add("A senha deve conter pelo menos uma letra maiúscula.");
        }
        if (!senha.matches(".*[a-z].*")) {
            erros.add("A senha deve conter pelo menos uma letra minúscula.");
        }
        if (!senha.matches(".*[0-9].*")) {
            erros.add("A senha deve conter pelo menos um número.");
        }
        if (!senha.matches(".*[^a-zA-Z0-9].*")) {
            erros.add("A senha deve conter pelo menos um símbolo (ex: @, #, $, %).");
        }

        return erros;
    }

        /**
         * Executa a responsabilidade de atualizaSenha.
         *
         * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
         * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
         * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
         * antes de considerar o cenário concluído.
         */
        public void atualizaSenha(UsuarioModel usuario, String senhaNova, String confirmaSenha) {

        // 1. Verifica se a nova senha é igual a confirmação de nova senha
        if (!senhaNova.equals(confirmaSenha)) {
            throw new BusinessException("A nova senha e a confirmação de senha não confere.");
        }
        // 2. Verifica se a nova senha é uma senha válida
        var erros = validarSenha(senhaNova);
        if (!erros.isEmpty()) {
            throw new BusinessException(String.join("\n", erros));
        }
        // 3. Atualiza a senha
        usuario.setSenha(passwordEncoder.encode(senhaNova));
        usuarioRepository.save(usuario);

    }

}