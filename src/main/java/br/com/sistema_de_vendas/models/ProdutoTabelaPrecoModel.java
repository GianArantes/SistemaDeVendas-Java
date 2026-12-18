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
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "produto_tabela_preco",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_produto_tabela_preco",
            columnNames = {"produto_id", "tabela_preco_id"}
        )
    }
)
@AllArgsConstructor
@NoArgsConstructor
@Data
/**
 * Classe ProdutoTabelaPrecoModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoTabelaPrecoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private ProdutoModel produto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tabela_preco_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private TabelaPrecoModel tabelaPreco;

    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal preco;

}

