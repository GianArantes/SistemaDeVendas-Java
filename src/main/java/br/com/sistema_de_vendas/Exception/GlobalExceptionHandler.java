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

import br.com.sistema_de_vendas.DTOs.ErroDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Converte erros de Bean Validation (@Valid) em uma lista de DTOs (HTTP 400).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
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
    public ResponseEntity<ErroDTO> handleValidationException(ValidationException ex) {
        return ResponseEntity.badRequest().body(new ErroDTO("validacao", ex.getMessage()));
    }

    /**
     * Converte uma exceção de conflito de regra de negócio em HTTP 409.
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErroDTO> handleBusiness(BusinessException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErroDTO("geral", ex.getMessage()));
    }

    /**
     * Retorna um erro genérico para exceções inesperadas do servidor (HTTP 500).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroDTO> handleGenericException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErroDTO("geral", "Erro interno do servidor"));
    }
}