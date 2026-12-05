/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter 
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "venda_itens")
public class VendaItemModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "venda_id", nullable = false)
    private VendaModel venda;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    private ProdutoModel produto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_tabela_preco_id", nullable = false)
    private ProdutoTabelaPrecoModel produtoTabelaPreco;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private BigDecimal precoUnitario;

    @Column(nullable = false)
    private BigDecimal valorBruto;

    @Column(nullable = false)
    private BigDecimal descontoPercentual;

    @Column(nullable = false)
    private BigDecimal valorLiquido;

    @Column(nullable = false)
    private BigDecimal valorIpi;

    @Column(nullable = false)
    private BigDecimal valorSt;

    @Column(nullable = false)
    private BigDecimal custoUnitarioCliente;

    public void setId(Long id) {
        this.id = id;
    }

    public void setVenda(VendaModel venda) {
        this.venda = venda;
    }

    public void setProduto(ProdutoModel produto) {
        this.produto = produto;
    }

    public void setProdutoTabelaPreco(ProdutoTabelaPrecoModel produtoTabelaPreco) {
        this.produtoTabelaPreco = produtoTabelaPreco;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

public void setPrecoUnitario(BigDecimal precoUnitario) {
        if (precoUnitario != null) {
            this.precoUnitario = precoUnitario;
        } else if (this.produtoTabelaPreco != null) {
            this.precoUnitario = this.produtoTabelaPreco.getPreco();
        } else {
            this.precoUnitario = null;
        }
    }

    public void setValorBruto(BigDecimal valorBruto) {
        if (quantidade == null || precoUnitario == null) {
            this.valorBruto = null;
            return;
        }

        BigDecimal cem = BigDecimal.valueOf(100);
        BigDecimal desconto = descontoPercentual != null ? descontoPercentual : BigDecimal.ZERO;
        BigDecimal fatorDesconto = BigDecimal.ONE.subtract(desconto.divide(cem, MathContext.DECIMAL128));
        BigDecimal ipi = produto != null ? produto.getIpi() : BigDecimal.ZERO;
        ipi = BigDecimal.ONE.add(ipi.divide(cem, MathContext.DECIMAL128));

        this.valorBruto = BigDecimal.valueOf(quantidade)
                .multiply(precoUnitario)
                .multiply(fatorDesconto)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public void setDescontoPercentual(BigDecimal descontoPercentual) {
        this.descontoPercentual = descontoPercentual;
    }

    public void setValorLiquido(BigDecimal valorLiquido) {
        this.valorLiquido = valorLiquido;
    }

    public void setValorIpi(BigDecimal valorIpi) {
        this.valorIpi = valorIpi;
    }

    public void setValorSt(BigDecimal valorSt) {
        this.valorSt = valorSt;
    }

    public void setCustoUnitarioCliente(BigDecimal custoUnitarioCliente) {
        this.custoUnitarioCliente = custoUnitarioCliente;
    }


    


}
