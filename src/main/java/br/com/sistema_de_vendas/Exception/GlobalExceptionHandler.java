/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.Exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import br.com.sistema_de_vendas.dtos.ErroDTO;

@RestControllerAdvice
/**
 * Classe GlobalExceptionHandler do pacote br.com.sistema_de_vendas.Exception.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class GlobalExceptionHandler {

    /**
     * Converte erros de Bean Validation (@Valid) em uma lista de DTOs (HTTP 400).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    /**
     * Executa a responsabilidade de handleValidationErrors.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<List<ErroDTO>> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<ErroDTO> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(f -> new ErroDTO(f.getField(), f.getDefaultMessage()))
                .toList();
        return ResponseEntity.badRequest().body(errors);
    }

    /**
     * Converte erros de validação de entrada/campos em HTTP 400.
     */
    @ExceptionHandler(ValidationException.class)
    /**
     * Executa a responsabilidade de handleValidationException.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ErroDTO> handleValidationException(ValidationException ex) {
        return ResponseEntity.badRequest().body(new ErroDTO("validacao", ex.getMessage()));
    }

    /**
     * Converte uma exceção de conflito de regra de negócio em HTTP 409.
     */
    @ExceptionHandler(BusinessException.class)
    /**
     * Executa a responsabilidade de handleBusiness.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ErroDTO> handleBusiness(BusinessException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErroDTO("geral", ex.getMessage()));
    }

    /**
     * Retorna um erro genérico para exceções inesperadas do servidor (HTTP 500).
     */
    @ExceptionHandler(Exception.class)
    /**
     * Executa a responsabilidade de handleGenericException.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ErroDTO> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErroDTO("geral", "Erro interno do servidor"));
    }
}