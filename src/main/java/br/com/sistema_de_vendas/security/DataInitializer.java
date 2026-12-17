package br.com.sistema_de_vendas.security;

import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.UsuarioRole;
import br.com.sistema_de_vendas.models.Enum.UsuarioStatus;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;

import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Verifica se já existe um admin para não duplicar toda vez que iniciar
            if (repository.count() == 0) {
                UsuarioModel usuario = new UsuarioModel();
                usuario.setId(UUID.fromString("3dc3fb30-2317-4f75-932d-1a38a651267c"));
                usuario.setEmail("gian_arantes@hotmail.com");
                usuario.setSenha(passwordEncoder.encode("admin")); // criptografa a senha
                usuario.setNomeCompleto("Administrador");
                usuario.setApelido("Admin");
                usuario.setTelefone("13991953399");
                usuario.setStatus(UsuarioStatus.ATIVO);
                usuario.setRole(UsuarioRole.ROLE_ADMIN);
                repository.save(usuario);
                System.out.println(">>> Usuário ADMIN criado com sucesso!");
            } else {
                System.out.println(">>> Usuário ADMIN já existe no banco.");
            }
        };
    }
}