/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sistema_de_vendas.models.PastaModel;

/**
 * Classe PastaRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface PastaRepository extends JpaRepository<PastaModel, Long> {
    @Override
    @EntityGraph(attributePaths = {"criador", "usuarios"})
    List<PastaModel> findAll();

    @EntityGraph(attributePaths = {"criador", "usuarios"})
    List<PastaModel> findAllByCriador_Id(UUID criadorId);
}