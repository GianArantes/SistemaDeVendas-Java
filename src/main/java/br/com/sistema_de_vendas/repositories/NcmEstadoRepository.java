/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.sistema_de_vendas.models.NcmEstadoModel;

@Repository
/**
 * Classe NcmEstadoRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface NcmEstadoRepository extends JpaRepository<NcmEstadoModel, UUID> {

    /**
     * Retorna estados de um NCM ordenados em ordem alfabética.
     */
    List<NcmEstadoModel> findByNcmIdOrderByEstadoAsc(UUID ncmId);

    /**
     * Busca a alíquota do NCM para um estado específico.
     */
    Optional<NcmEstadoModel> findByNcmCodigoAndEstadoIgnoreCase(String codigo, String estado);

}

