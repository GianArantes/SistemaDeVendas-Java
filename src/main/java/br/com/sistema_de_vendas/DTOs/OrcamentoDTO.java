package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record OrcamentoDTO(

String estado,
UUID vendedorId,
Long tabelaPreco,
BigDecimal desconto,
List<OrcamentoItemDTO> itens


) {

}
