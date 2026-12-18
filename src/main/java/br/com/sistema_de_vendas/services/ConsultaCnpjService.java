package br.com.sistema_de_vendas.services;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.http.client.ClientHttpResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.CnpjResponseDTO;

@Service
/**
 * Classe ConsultaCnpjService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ConsultaCnpjService {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final RestClient restClient;

    /**
     * Executa a responsabilidade de ConsultaCnpjService.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ConsultaCnpjService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://brasilapi.com.br/api/cnpj/v1")
                .defaultHeader("Accept", "application/json")
                .defaultHeader("User-Agent", "sistema-de-vendas/1.0")
                .build();
    }

    /**
     * Executa a responsabilidade de consultar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public CnpjResponseDTO consultar(String cnpj) {

        String cnpjSanitizado = cnpj == null ? ""
                : cnpj
                        .replaceAll("[\\t\\r\\n'\"]", "") // remove tabs, quebras de linha e aspas
                        .trim();

        if (!isCnpjValido(cnpjSanitizado)) {
            throw new IllegalArgumentException("CNPJ inválido.");
        }

        cnpjSanitizado = cnpj == null ? "" : cnpj.replaceAll("\\D", "");
        cnpjSanitizado.trim();
        if (cnpjSanitizado.length() != 14) {
            throw new BusinessException("CNPJ deve conter 14 dígitos.");
        }

        if (!isCnpjValido(cnpjSanitizado)) {
            throw new BusinessException("CNPJ inválido.");
        }
        try {
            BrasilApiCnpjResponse externa = restClient.get()
                    .uri("/{cnpj}", cnpjSanitizado)
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError(), (req, res) -> {
                        String corpoErro = lerCorpoErro(res);
                        int status = res.getStatusCode().value();

                        if (status == 400) {
                            throw new IllegalArgumentException(
                                    "CNPJ inválido na consulta externa."
                                            + (corpoErro.isBlank() ? "" : " Detalhe: " + corpoErro));
                        }
                        if (status == 404) {
                            throw new BusinessException("CNPJ não encontrado na base externa.");
                        }
                        if (status == 429) {
                            throw new BusinessException("Limite de consultas à API externa atingido.");
                        }
                        throw new BusinessException("Erro na consulta do CNPJ: " + res.getStatusCode());
                    })
                    .onStatus(status -> status.is5xxServerError(), (req, res) -> {
                        throw new BusinessException("Serviço externo de CNPJ indisponível.");
                    })
                    .body(BrasilApiCnpjResponse.class);

            if (externa == null) {
                throw new BusinessException("Resposta vazia da API de CNPJ.");
            }

            return toResponse(externa, cnpjSanitizado);

        } catch (IllegalArgumentException ex) {
            throw ex;
        } catch (RestClientException ex) {
            throw new BusinessException("Falha ao comunicar com o serviço de CNPJ.", ex);
        }
    }

    /**
     * Executa a responsabilidade de lerCorpoErro.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private String lerCorpoErro(ClientHttpResponse res) {
        try {
            return new String(res.getBody().readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "";
        }
    }

    /**
     * Executa a responsabilidade de isCnpjValido.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public boolean isCnpjValido(String cnpj) {
        if (cnpj == null) {
            return false;
        }

        String digitos = cnpj.replaceAll("\\D", "");
        if (digitos.length() != 14) {
            return false;
        }

        // Rejeita sequências onde todos os dígitos são iguais (ex.: 00000000000000)
        if (digitos.matches("(\\d)\\1{13}")) {
            return false;
        }

        int[] pesosPrimeiroDigito = { 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };
        int[] pesosSegundoDigito = { 6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };

        int primeiroDigito = calcularDigitoVerificador(digitos.substring(0, 12), pesosPrimeiroDigito);
        int segundoDigito = calcularDigitoVerificador(digitos.substring(0, 12) + primeiroDigito, pesosSegundoDigito);

        char dv1Esperado = Character.forDigit(primeiroDigito, 10);
        char dv2Esperado = Character.forDigit(segundoDigito, 10);

        return digitos.charAt(12) == dv1Esperado && digitos.charAt(13) == dv2Esperado;
    }

    /**
     * Executa a responsabilidade de calcularDigitoVerificador.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private int calcularDigitoVerificador(String base, int[] pesos) {
        int soma = 0;
        for (int i = 0; i < pesos.length; i++) {
            int numero = Character.getNumericValue(base.charAt(i));
            soma += numero * pesos[i];
        }
        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    /**
     * Executa a responsabilidade de toResponse.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private CnpjResponseDTO toResponse(BrasilApiCnpjResponse api, String cnpjLimpo) {
        return new CnpjResponseDTO(
                cnpjLimpo,
                api.razaoSocial(),
                api.nomeFantasia(),
                api.dataAbertura(),
                api.situacaoCadastral(),
                api.cep(),
                api.logradouro(),
                api.numero(),
                api.complemento(),
                api.bairro(),
                api.municipio(),
                api.uf());
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    private record BrasilApiCnpjResponse(
            @JsonProperty("razao_social") String razaoSocial,
            @JsonProperty("nome_fantasia") String nomeFantasia,
            @JsonProperty("data_inicio_atividade") String dataAbertura,
            @JsonProperty("descricao_situacao_cadastral") String situacaoCadastral,
            String cep,
            String logradouro,
            String numero,
            String complemento,
            String bairro,
            String municipio,
            String uf) {
    }
}