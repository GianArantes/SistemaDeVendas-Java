/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import java.time.LocalDate;
import java.util.UUID;

import br.com.sistema_de_vendas.models.Enum.TipoPessoa;
import jakarta.validation.constraints.NotBlank;



/**
 * Classe ClienteDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record ClienteDTO(
        UUID usuarioId,
        TipoPessoa tipoPessoa,
        String nomeOficial,
        LocalDate dataFundacao,
        String nomeFantasia,
        @NotBlank(message = "Documento é obrigatório") String documento,
        String ie,
        EnderecoDTO enderecoRegistro,
        EnderecoDTO enderecoEntrega,
        EnderecoDTO enderecoCobranca,
        String email,
        String telefone,
        String situacaoCadastral,
        String status) {
}