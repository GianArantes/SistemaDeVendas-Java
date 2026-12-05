/*
 * Copyright (C) 2026 Jean Paulo Arantes (Gian)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;

public record VendaItemResponseDTO(
    Long produtoId,
    Integer quantidade,
    BigDecimal precoUnitario,
    BigDecimal valorBruto,
    BigDecimal descontoPercentual,
    BigDecimal valorLiquido,
    BigDecimal valorIpi,
    BigDecimal valorSt,
    BigDecimal custoUnitarioCliente
) {
}
