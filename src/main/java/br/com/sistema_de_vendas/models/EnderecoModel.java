/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "enderecos")
@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * Classe EnderecoModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class EnderecoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UUID id;

    @Column(nullable = false, length = 200)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String logradouro;

    @Column(nullable = false, length = 20)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String numero;

    @Column(length = 100)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String complemento;

    @Column(nullable = false, length = 20)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String cep;

    @Column(nullable = false, length = 100)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String bairro;

    @Column(nullable = false, length = 100)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String cidade;

    @Column(nullable = false, length = 2)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String estado;
}

