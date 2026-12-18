/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.time.LocalDate;
import java.util.UUID;
import br.com.sistema_de_vendas.models.Enum.ClienteStatus;
import br.com.sistema_de_vendas.models.Enum.TipoPessoa;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Data
@Table(name = "clientes", uniqueConstraints = @UniqueConstraint(columnNames = { "pasta_id", "cpf_cnpj" }))
@AllArgsConstructor
@NoArgsConstructor
/**
 * Classe ClienteModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ClienteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UsuarioModel usuario;

    @Column(nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private LocalDate dataFundacao;

    @Column(nullable = true, length = 200)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String nomeOficial;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private TipoPessoa tipoPessoa;

    @Column(nullable = true, length = 200)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String nomeFantasia;

    @Column(nullable = false, length = 14)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String documento;

    @Column(nullable = true, length = 30)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String ie;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "endereco_registro_id", nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private EnderecoModel enderecoRegistro;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "endereco_entrega_id", nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private EnderecoModel enderecoEntrega;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "endereco_cobranca_id", nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private EnderecoModel enderecoCobranca;

    @Column(nullable = true, unique = false, length = 100)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String email;

    @Column(nullable = true, length = 30)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String telefone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private ClienteStatus status;

    @Column(nullable = true, length = 30)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String situacaoCadastral;

}

