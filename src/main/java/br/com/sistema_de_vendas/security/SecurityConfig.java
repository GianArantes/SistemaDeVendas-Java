package br.com.sistema_de_vendas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
/**
 * Classe SecurityConfig do pacote br.com.sistema_de_vendas.security.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class SecurityConfig {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final SecurityFilter securityFilter;

    @Bean
    /**
     * Executa a responsabilidade de securityFilterChain.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                       

                        // --- LIBERAÇÃO DO SWAGGER ---
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/swagger-resources/**",
                                "/docs/**", // caminho parametrizado no application.properties
                                "/webjars/**")
                        .permitAll()
                        // ----------------------------

                        // 1. Rotas de Sempre liberadas
                        .requestMatchers(HttpMethod.POST, "/auth/**").permitAll()

                        // 2. Rotas de Moderação (Protegidas)

                        // Restrição por Role: Apenas ADMIN podem deletar
                        .requestMatchers(HttpMethod.DELETE, "/clientes/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/ncms/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/ncms-estados/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/pastas/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/litragem/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/produtos/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/transportadoras/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/categorias/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/usuarios/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/tabela-preco/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/produto-tabela-preco/**").hasAuthority("ROLE_ADMIN")

                        // Aqui TUDO exige autenticação
                        .requestMatchers("/clientes/**").authenticated()
                        .requestMatchers("/cnpj/**").authenticated()
                        .requestMatchers("/ncms/**").authenticated()
                        .requestMatchers("/ncms-estados/**").authenticated()
                        .requestMatchers("/pastas/**").authenticated()
                        .requestMatchers("/pedidos/**").authenticated()
                        .requestMatchers("/prazos/**").authenticated()
                        .requestMatchers("/categorias/**").authenticated()
                        .requestMatchers("/produtos/**").authenticated()
                        .requestMatchers("/litragem/**").authenticated()
                        .requestMatchers("/produto-tabela-preco/**").authenticated()
                        .requestMatchers("/tabela-preco/**").authenticated()
                        .requestMatchers("/transportadoras/**").authenticated()
                        .requestMatchers("/usuarios/**").authenticated()

                        // Demais partes livres (à testar as funcionalidades)
                        .anyRequest().authenticated())
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    /**
     * Executa a responsabilidade de passwordEncoder.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    /**
     * Executa a responsabilidade de authenticationManager.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

}