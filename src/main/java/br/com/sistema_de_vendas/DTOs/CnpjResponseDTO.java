package br.com.sistema_de_vendas.dtos;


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
