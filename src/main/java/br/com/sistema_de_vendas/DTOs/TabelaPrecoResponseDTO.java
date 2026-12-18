/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import java.time.LocalDate;

import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.Enum.TabelaStatus;

/**
 * Classe TabelaPrecoResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record TabelaPrecoResponseDTO(
    Long id,
    String nomeTabela,
    LocalDate dataCriacao,
    TabelaStatus status
) {
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static TabelaPrecoResponseDTO fromModel(TabelaPrecoModel model) {
        return new TabelaPrecoResponseDTO(
            model.getId(),
            model.getNomeTabela(),
            model.getDataCriacao(),
            model.getStatus()
        );
    }
}