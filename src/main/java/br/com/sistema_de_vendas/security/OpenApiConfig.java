package br.com.sistema_de_vendas.security;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/**
 * Classe OpenApiConfig do pacote br.com.sistema_de_vendas.security.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class OpenApiConfig {

    @Bean
    /**
     * Executa a responsabilidade de customOpenAPI.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("API Agendamento Estético")
                        .version("1.0")
                        .description("Documentação da API de agendamentos"))
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}

