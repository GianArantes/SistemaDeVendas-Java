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
/**
 * Classe NcmModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class NcmModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UUID id;

    @Column(unique = true, nullable = false, length = 8)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String codigo;

    @Column(nullable = false, length = 255)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String descricao;

    @OneToMany(mappedBy = "ncm", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<NcmEstadoModel> aliquotasPorEstado = new ArrayList<>();

    /**
     * Executa a responsabilidade de adicionarAliquotaEstado.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void adicionarAliquotaEstado(NcmEstadoModel item) {
        this.aliquotasPorEstado.add(item);
        item.setNcm(this);
    }

}

