/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.Exception;

/**
 * Classe ValidationException do pacote br.com.sistema_de_vendas.Exception.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ValidationException extends RuntimeException {

    /**
     * Executa a responsabilidade de ValidationException.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Executa a responsabilidade de ValidationException.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}