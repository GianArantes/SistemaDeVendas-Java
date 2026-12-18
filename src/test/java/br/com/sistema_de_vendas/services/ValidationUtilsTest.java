/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import br.com.sistema_de_vendas.Exception.BusinessException;

class ValidationUtilsTest {

    @Test
    void deveValidarTextoObrigatorio() {
        assertDoesNotThrow(() -> ValidationUtils.assertNotBlank("valor", "campo"));
        assertThrows(BusinessException.class, () -> ValidationUtils.assertNotBlank(" ", "campo"));
    }

    @Test
    void deveValidarEmail() {
        assertDoesNotThrow(() -> ValidationUtils.assertEmail("usuario@example.com", "email"));
        assertThrows(BusinessException.class, () -> ValidationUtils.assertEmail("invalido", "email"));
    }

    @Test
    void deveValidarCnpj() {
        assertThrows(BusinessException.class, () -> ValidationUtils.assertCnpj("123", "cnpj"));
    }

    @Test
    void deveValidarUf() {
        assertDoesNotThrow(() -> ValidationUtils.assertState("SP"));
        assertThrows(BusinessException.class, () -> ValidationUtils.assertState("S"));
    }

    @Test
    void deveValidarValorNaoNegativo() {
        assertDoesNotThrow(() -> ValidationUtils.assertNonNegative(BigDecimal.ZERO, "valor"));
        assertThrows(BusinessException.class,
                () -> ValidationUtils.assertNonNegative(BigDecimal.valueOf(-1), "valor"));
    }
}
