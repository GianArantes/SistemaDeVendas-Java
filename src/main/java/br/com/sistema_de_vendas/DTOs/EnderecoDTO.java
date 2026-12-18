/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.dtos;

import br.com.sistema_de_vendas.models.EnderecoModel;
import jakarta.validation.constraints.NotBlank;

/**
 * Classe EnderecoDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record EnderecoDTO(
                @NotBlank(message = "Logradouro é obrigatório") String logradouro,
                @NotBlank(message = "Número é obrigatório") String numero,
                String complemento,
                @NotBlank(message = "CEP é obrigatório") String cep,
                @NotBlank(message = "Bairro é obrigatório") String bairro,
                @NotBlank(message = "Cidade é obrigatória") String cidade,
                @NotBlank(message = "Estado é obrigatório") String estado) {

        /**
         * Executa a responsabilidade de toDTO.
         *
         * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
         * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
         * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
         * antes de considerar o cenário concluído.
         */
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

