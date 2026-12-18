package br.com.sistema_de_vendas.dtos;


/**
 * Classe CnpjResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record CnpjResponseDTO(

        String cnpj,
        String razaoSocial,
        String nomeFantasia,
        String dataAbertura,
        String situacaoCadastral,
        String cep,
        String logradouro,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String uf

) {

}

