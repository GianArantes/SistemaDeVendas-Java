/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

/**
 * Classe ProdutoTabelaPrecoDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ProdutoTabelaPrecoDTO(
    Long tabelaPrecoId,
    Long produtoId, // ID do produto original
    BigDecimal preco // Exemplo de campo que costuma ter em tabelas de preço
) {}