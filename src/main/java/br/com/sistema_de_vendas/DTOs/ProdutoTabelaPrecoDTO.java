/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;

public record ProdutoTabelaPrecoDTO(
    Long tabelaPrecoId,
    Long produtoId, // ID do produto original
    BigDecimal preco // Exemplo de campo que costuma ter em tabelas de preço
) {}