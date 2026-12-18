/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor 
@Data
@Table(name = "produtos")
/**
 * Classe ProdutoModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Long id;

    @Column(nullable = false, length = 100)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String refNf;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "pasta_id", nullable = false) 
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private PastaModel pasta;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private ProdutoCategoriaModel categoria;

    @Column(nullable = false, length = 200)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String nome;

    @ManyToOne(optional = false)
    @JoinColumn(name = "litragem_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private ProdutoLitragemModel litragem;

    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Integer qtdPorEmbalagem;

    @Column(nullable = false, precision = 10, scale = 2)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal ipi;

    @Column(nullable = false, precision = 10, scale = 3)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal peso;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ncm_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private NcmModel ncm;  


}

