/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.math.BigDecimal;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "ncm_aliquota_estado", uniqueConstraints = @UniqueConstraint(columnNames = {"ncm_id", "estado"}))
/**
 * Classe NcmEstadoModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class NcmEstadoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UUID id;

    @Column(nullable = false, length = 2)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String estado;

    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal aliquota;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ncm_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private NcmModel ncm;

}

