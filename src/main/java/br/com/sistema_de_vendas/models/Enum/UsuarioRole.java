/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models.Enum;

public enum UsuarioRole {

    ROLE_ADMIN("admin"),
    ROLE_GESTAO("gerente"),
    ROLE_REPRESENTANTEVIP("representante_vip"),
    ROLE_REPRESENTANTE("representante");

    private String role;

    UsuarioRole(String role){ this.role = role; }

    public String getRole() {
        return role;
    }
}
