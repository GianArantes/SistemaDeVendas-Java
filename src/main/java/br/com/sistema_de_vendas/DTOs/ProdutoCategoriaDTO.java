/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * Classe ProdutoCategoriaDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ProdutoCategoriaDTO(
    @NotBlank(message = "Nome é obrigatório")
    String nome
) {

}

