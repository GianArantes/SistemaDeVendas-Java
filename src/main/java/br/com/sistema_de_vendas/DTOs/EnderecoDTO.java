/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import br.com.sistema_de_vendas.models.EnderecoModel;
import jakarta.validation.constraints.NotBlank;

public record EnderecoDTO(
                @NotBlank(message = "Logradouro é obrigatório") String logradouro,
                @NotBlank(message = "Número é obrigatório") String numero,
                String complemento,
                @NotBlank(message = "CEP é obrigatório") String cep,
                @NotBlank(message = "Bairro é obrigatório") String bairro,
                @NotBlank(message = "Cidade é obrigatória") String cidade,
                @NotBlank(message = "Estado é obrigatório") String estado) {

        public static EnderecoDTO toDTO(EnderecoModel model) {
                return new EnderecoDTO(
                                model.getLogradouro(),
                                model.getNumero(),
                                model.getComplemento(),
                                model.getCep(),
                                model.getBairro(),
                                model.getCidade(),
                                model.getEstado());
        }
}
