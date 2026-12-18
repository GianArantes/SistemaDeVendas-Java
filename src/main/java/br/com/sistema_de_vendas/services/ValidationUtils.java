/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.regex.Pattern;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.EnderecoDTO;

/**
 * Classe ValidationUtils do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public final class ValidationUtils {

    /**
     * Executa a responsabilidade de compile.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Pattern CNPJ_PATTERN = Pattern.compile("\\d{14}");
    /**
     * Executa a responsabilidade de compile.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    /**
     * Executa a responsabilidade de compile.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Pattern NCM_PATTERN = Pattern.compile("\\d{8}");
    /**
     * Executa a responsabilidade de compile.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Pattern CEP_PATTERN = Pattern.compile("\\d{8}");
    /**
     * Executa a responsabilidade de compile.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static final Pattern STATE_PATTERN = Pattern.compile("[A-Za-z]{2}");

    /**
     * Executa a responsabilidade de ValidationUtils.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private ValidationUtils() {
        // Utilitário estático
    }

    /**
     * Executa a responsabilidade de assertNotBlank.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertNotBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new BusinessException(fieldName + " é obrigatório");
        }
    }

    /**
     * Executa a responsabilidade de assertMinLength.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertMinLength(String value, int minLength, String fieldName) {
        if (value == null || value.length() < minLength) {
            throw new BusinessException(fieldName + " deve ter ao menos " + minLength + " caracteres");
        }
    }

    /**
     * Executa a responsabilidade de assertEmail.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertEmail(String value, String fieldName) {
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new BusinessException(fieldName + " deve ser um email válido");
        }
    }

    /**
     * Executa a responsabilidade de assertCnpj.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertCnpj(String value, String fieldName) {
        if (!CNPJ_PATTERN.matcher(value).matches()) {
            throw new BusinessException(fieldName + " deve conter exatamente 14 dígitos numéricos");
        }
    }

    /**
     * Executa a responsabilidade de assertValidUUID.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertValidUUID(String value, String fieldName) {
        try {
            UUID.fromString(value);
        } catch (IllegalArgumentException ex) {
            throw new BusinessException(fieldName + " deve ser um UUID válido");
        }
    }

    /**
     * Executa a responsabilidade de validateEnderecoDTO.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void validateEnderecoDTO(EnderecoDTO dto, String fieldName) {
        if (dto == null) {
            throw new BusinessException(fieldName + " é obrigatório");
        }
        assertNotBlank(dto.logradouro(), fieldName + ".logradouro");
        assertNotBlank(dto.numero(), fieldName + ".numero");
        assertNotBlank(dto.cep(), fieldName + ".cep");
        assertCep(dto.cep(), fieldName + ".cep");
        assertNotBlank(dto.bairro(), fieldName + ".bairro");
        assertNotBlank(dto.cidade(), fieldName + ".cidade");
        assertNotBlank(dto.estado(), fieldName + ".estado");
        assertState(dto.estado());
    }

    /**
     * Executa a responsabilidade de assertCep.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private static void assertCep(String value, String fieldName) {
        if (!CEP_PATTERN.matcher(value).matches()) {
            throw new BusinessException(fieldName + " deve conter exatamente 8 dígitos");
        }
    }

    /**
     * Executa a responsabilidade de assertValidEnum.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static <E extends Enum<E>> void assertValidEnum(String value, Class<E> enumClass, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new BusinessException(fieldName + " não pode ser vazio ou nulo.");
        }

        String normalized = value.trim().toUpperCase();
        try {
            Enum.valueOf(enumClass, normalized);
        } catch (IllegalArgumentException ex) {
            throw new BusinessException(
                    fieldName + " deve ser um valor válido de " + enumClass.getSimpleName());
        }
    }

    /**
     * Executa a responsabilidade de assertNcm.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertNcm(String value) {
        if (!NCM_PATTERN.matcher(value).matches()) {
            throw new BusinessException("codigo deve conter exatamente 8 dígitos");
        }
    }

    /**
     * Executa a responsabilidade de assertState.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertState(String value) {
        if (!STATE_PATTERN.matcher(value).matches()) {
            throw new BusinessException("estado deve conter exatamente 2 letras");
        }
    }

    /**
     * Executa a responsabilidade de assertNonNegative.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static void assertNonNegative(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new BusinessException(fieldName + " é obrigatória");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException(fieldName + " não pode ser negativa");
        }
    }


}

