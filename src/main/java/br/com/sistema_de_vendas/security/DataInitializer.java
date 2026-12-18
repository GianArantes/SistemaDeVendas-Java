package br.com.sistema_de_vendas.security;

import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.UsuarioRole;
import br.com.sistema_de_vendas.models.Enum.UsuarioStatus;
import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
/**
 * Classe DataInitializer do pacote br.com.sistema_de_vendas.security.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository, PastaRepository pastaRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Verifica se já existe um admin para não duplicar toda vez que iniciar
            if (usuarioRepository.count() == 0) {
                UsuarioModel usuario = new UsuarioModel();
                usuario.setEmail("gian_arantes@hotmail.com");
                usuario.setSenha(passwordEncoder.encode("admin")); // criptografa a senha
                usuario.setNomeCompleto("Administrador");
                usuario.setApelido("Admin");
                usuario.setTelefone("13991953399");
                usuario.setStatus(UsuarioStatus.ATIVO);
                usuario.setRole(UsuarioRole.ROLE_ADMIN);
                usuarioRepository.save(usuario);
                PastaModel pasta = new PastaModel();
                pasta.setAtiva(true);
                pasta.setDescricao("Indústria de Diluentes e Solventes");
                pasta.setNome("Itaquá");
                pasta.setCriador(usuario);
                pastaRepository.save(pasta);

                System.out.println(">>> Usuário ADMIN e Pasta inicial criada com sucesso!");
            } else {
                System.out.println(">>> Usuário ADMIN e Pasta já existem no banco.");
            }
        };
    }
}