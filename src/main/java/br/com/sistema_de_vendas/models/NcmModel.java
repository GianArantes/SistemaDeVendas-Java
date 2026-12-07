/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
@Table(name = "ncm")
public class NcmModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false, length = 8)
    private String codigo;

    @Column(nullable = false, length = 255)
    private String descricao;

    @OneToMany(mappedBy = "ncm", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NcmEstadoModel> aliquotasPorEstado = new ArrayList<>();

    public void adicionarAliquotaEstado(NcmEstadoModel item) {
        this.aliquotasPorEstado.add(item);
        item.setNcm(this);
    }

}
