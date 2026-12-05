package br.com.sistema_de_vendas.DTOs;

public record ClienteCnpjResponseDTO(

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
