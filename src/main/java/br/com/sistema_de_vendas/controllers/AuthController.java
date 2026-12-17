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
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.security.TokenService;
import br.com.sistema_de_vendas.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioService usuarioService;

    
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginDTO loginDTO) {

        // 1. Cria o objeto de autenticação com e-mail e senha
        var loginSenha = new UsernamePasswordAuthenticationToken(loginDTO.email(), loginDTO.senha());

        // 2. Autentica (o Spring Security vai chamar o seu UserDetailsService aqui)
        var auth = this.authenticationManager.authenticate(loginSenha);

        // 3. Pega o usuário autenticado e gera o token
        var usuario = (UsuarioModel) auth.getPrincipal();
        var token = tokenService.gerarToken(usuario);

        // 4. Retorna o token no corpo da resposta como JSON
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        // Limpa o contexto de segurança do Spring no servidor para a requisição atual
        SecurityContextHolder.clearContext();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioModel> registrar(@RequestBody @Valid UsuarioDTO dto) {
        return ResponseEntity.ok(usuarioService.criarUsuario(dto, true));

    }

    @PostMapping("/solicitar-recuperacao")
    public ResponseEntity<String> solicitarRecuperacao(@RequestBody String email) {

        // Chama o método no service para trocar a senha
        usuarioService.esqueciSenha(email);

        // Por segurança, sempre retornamos "OK", mesmo que o e-mail não exista
        // Isso evita que hackers "pesquem" e-mails válidos na sua base.
        return ResponseEntity.ok("Se o e-mail existir em nossa base, um link de recuperação será enviado.");
    }

    @PostMapping("/recuperar-senha")
    public ResponseEntity<String> processarRecuperacao(@RequestBody RedefinirSenhaInputDTO dto) {

        usuarioService.redefinirSenha(dto);

        return ResponseEntity.ok("Senha alterada com sucesso!");
    }

}
