/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;

/**
 * Classe ProdutoDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ProdutoDTO(

        @NotBlank(message = "Nome é obrigatório")
        String nome,
        @NotBlank(message = "Referência NF é obrigatória")
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        String refNf,
        
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal peso,
        
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal ipi,
        
        @JsonFormat(shape = JsonFormat.Shape.STRING)
        Integer qtdPorEmbalagem,
        
        Long litragemId,
        
        Long categoriaId,
        
        String ncmId

    ) {
}

