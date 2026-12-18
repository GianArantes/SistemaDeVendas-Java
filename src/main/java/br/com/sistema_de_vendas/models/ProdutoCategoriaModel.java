/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "produto_categoria", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"nome"})
})
@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * Classe ProdutoCategoriaModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoCategoriaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Long id;

    @Column(nullable = false, length = 100)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String nome;
}

