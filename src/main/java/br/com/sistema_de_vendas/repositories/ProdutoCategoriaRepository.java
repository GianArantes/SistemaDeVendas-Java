/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.sistema_de_vendas.models.ProdutoCategoriaModel;
import org.springframework.stereotype.Repository;

@Repository
/**
 * Classe ProdutoCategoriaRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface ProdutoCategoriaRepository extends JpaRepository<ProdutoCategoriaModel, Long> {

}

