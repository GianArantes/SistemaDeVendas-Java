/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models.Enum;

/**
 * Classe UsuarioRole do pacote br.com.sistema_de_vendas.models.Enum.
 * Responsável pelas responsabilidades de enum relacionadas ao fluxo da aplicação.
 */
public enum UsuarioRole {

    ROLE_ADMIN("admin"),
    ROLE_GESTAO("gerente"),
    ROLE_REPRESENTANTEVIP("representante_vip"),
    ROLE_REPRESENTANTE("representante");

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String role;

    UsuarioRole(String role){ this.role = role; }

    /**
     * Executa a responsabilidade de getRole.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public String getRole() {
        return role;
    }
}

