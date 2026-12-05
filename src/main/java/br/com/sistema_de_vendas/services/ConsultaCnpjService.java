package br.com.sistema_de_vendas.services;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.fasterxml.jackson.annotation.JsonProperty;

import br.com.sistema_de_vendas.DTOs.ClienteCnpjResponseDTO;

@Service 
public class ConsultaCnpjService {

    private final RestClient restClient;
    
    public ConsultaCnpjService(RestClient.Builder builder) {
        // Exemplo usando BrasilAPI (ajuste a baseUrl e o record interno conforme a API escolhida)
        this.restClient = builder
                .baseUrl("https://brasilapi.com.br/api/cnpj/v1")
                .build();
    }

public ClienteCnpjResponseDTO consultar(String cnpj) {
        String cnpjLimpo = cnpj == null ? "" : cnpj.replaceAll("\\D", "");
        if (cnpjLimpo.length() != 14) {
            throw new IllegalArgumentException("CNPJ deve conter 14 dígitos.");
        }

        try {
            BrasilApiCnpjResponse externa = restClient.get()
                    .uri("/{cnpj}", cnpjLimpo)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        if (res.getStatusCode().value() == 404) {
                            throw new RuntimeException("CNPJ não encontrado na base externa.");
                        }
                        if (res.getStatusCode().value() == 429) {
                            throw new RuntimeException("Limite de consultas à API externa atingido.");
                        }
                        throw new RuntimeException("Erro na consulta do CNPJ: " + res.getStatusCode());
                    })
                    .onStatus(HttpStatusCode::is5xxServerError, (req, res) -> {
                        throw new RuntimeException("Serviço externo de CNPJ indisponível.");
                    })
                    .body(BrasilApiCnpjResponse.class);

            if (externa == null) {
                throw new RuntimeException("Resposta vazia da API de CNPJ.");
            }

            return toResponse(externa, cnpjLimpo);

        } catch (RestClientException ex) {
            throw new RuntimeException("Falha ao comunicar com o serviço de CNPJ.", ex);
        }
    }

    private ClienteCnpjResponseDTO toResponse(BrasilApiCnpjResponse api, String cnpjLimpo) {
        return new ClienteCnpjResponseDTO(
                cnpjLimpo,
                api.razaoSocial(),
                api.nomeFantasia(),
                api.dataAbertura(),
                api.descricaoSituacaoCadastral(),
                api.cep(),
                api.logradouro(),
                api.numero(),
                api.complemento(),
                api.bairro(),
                api.municipio(),
                api.uf()
        );
    }

    private record BrasilApiCnpjResponse(
            @JsonProperty("razao_social") String razaoSocial,
            @JsonProperty("nome_fantasia") String nomeFantasia,
            @JsonProperty("descricao_situacao_cadastral") String descricaoSituacaoCadastral,
            @JsonProperty ("data_inicio_atividade") String dataAbertura,
            String cep,
            String logradouro,
            String numero,
            String complemento,
            String bairro,
            String municipio,
            String uf
    ) {}




}
