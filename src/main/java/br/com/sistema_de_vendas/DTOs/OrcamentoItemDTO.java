package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;

public record OrcamentoItemDTO(

Integer quantidade,
Long idProduto,
BigDecimal desconto

) {

    

}
