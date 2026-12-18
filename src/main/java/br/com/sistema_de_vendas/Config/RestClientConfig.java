package br.com.sistema_de_vendas.config;

import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration 
/**
 * Classe RestClientConfig do pacote br.com.sistema_de_vendas.Config.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class RestClientConfig {

    @Bean 
    /**
     * Executa a responsabilidade de restClientBuilder.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public RestClient.Builder restClientBuilder() {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(5));
        requestFactory.setReadTimeout(Duration.ofSeconds(10));

        return RestClient.builder()
                .requestFactory(requestFactory);
    }
}