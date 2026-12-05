/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.DTOs;

import java.time.LocalDate;

import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.Enum.TabelaStatus;

public record TabelaPrecoResponseDTO(
    Long id,
    String nomeTabela,
    LocalDate dataCriacao,
    TabelaStatus status
) {
    public static TabelaPrecoResponseDTO fromModel(TabelaPrecoModel model) {
        return new TabelaPrecoResponseDTO(
            model.getId(),
            model.getNomeTabela(),
            model.getDataCriacao(),
            model.getStatus()
        );
    }
}