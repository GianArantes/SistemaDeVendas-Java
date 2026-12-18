package br.com.sistema_de_vendas.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.dtos.LoginDTO;
import br.com.sistema_de_vendas.dtos.LoginResponseDTO;
import br.com.sistema_de_vendas.dtos.RedefinirSenhaInputDTO;
import br.com.sistema_de_vendas.dtos.UsuarioDTO;
import br.com.sistema_de_vendas.dtos.UsuarioResponseDTO;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.security.TokenService;
import br.com.sistema_de_vendas.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
/**
 * Classe AuthController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class AuthController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final AuthenticationManager authenticationManager;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final TokenService tokenService;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final UsuarioService usuarioService;

    
    @PostMapping("/login")
    /**
     * Executa a responsabilidade de login.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO) {

        // 1. Cria o objeto de autenticação com e-mail e senha
        var loginSenha = new UsernamePasswordAuthenticationToken(loginDTO.email(), loginDTO.senha());

        // 2. Autentica (o Spring Security vai chamar o seu UserDetailsService aqui)
        var auth = this.authenticationManager.authenticate(loginSenha);

        // 3. Pega o usuário autenticado e gera o token
        var usuario = (UsuarioModel) auth.getPrincipal();
        var token = tokenService.gerarToken(usuario);
        LoginResponseDTO dtoResponse = new LoginResponseDTO(token, UsuarioResponseDTO.fromModel(usuario));
            
        // 4. Retorna o token no corpo da resposta como JSON
        return ResponseEntity.ok(dtoResponse);
    }

    @PostMapping("/logout")
    /**
     * Executa a responsabilidade de logout.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<Void> logout() {
        // Limpa o contexto de segurança do Spring no servidor para a requisição atual
        SecurityContextHolder.clearContext();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/registro")
    /**
     * Executa a responsabilidade de registrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<UsuarioModel> registrar(@RequestBody @Valid UsuarioDTO dto) {
        return ResponseEntity.ok(usuarioService.criarUsuario(dto, true));

    }

    @PostMapping("/solicitar-recuperacao")
    /**
     * Executa a responsabilidade de solicitarRecuperacao.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<String> solicitarRecuperacao(@RequestBody String email) {

        // Chama o método no service para trocar a senha
        usuarioService.esqueciSenha(email);

        // Por segurança, sempre retornamos "OK", mesmo que o e-mail não exista
        // Isso evita que hackers "pesquem" e-mails válidos na sua base.
        return ResponseEntity.ok("Se o e-mail existir em nossa base, um link de recuperação será enviado.");
    }

    @PostMapping("/recuperar-senha")
    /**
     * Executa a responsabilidade de processarRecuperacao.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<String> processarRecuperacao(@RequestBody RedefinirSenhaInputDTO dto) {

        usuarioService.redefinirSenha(dto);

        return ResponseEntity.ok("Senha alterada com sucesso!");
    }

}

