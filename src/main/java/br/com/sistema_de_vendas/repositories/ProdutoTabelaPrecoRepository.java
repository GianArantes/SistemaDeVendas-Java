/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.sistema_de_vendas.models.ProdutoTabelaPrecoModel;

@Repository 
/**
 * Classe ProdutoTabelaPrecoRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface ProdutoTabelaPrecoRepository extends JpaRepository<ProdutoTabelaPrecoModel, Long> {

    Optional<ProdutoTabelaPrecoModel> findByTabelaPrecoIdAndProdutoId(Long tabelaPrecoId, Long produtoId);

    List<ProdutoTabelaPrecoModel> findByTabelaPrecoId(Long tabelaPrecoId);

    @Query("""
            SELECT ptp FROM ProdutoTabelaPrecoModel ptp
            JOIN FETCH ptp.produto
            WHERE ptp.tabelaPreco.id = :tabelaPrecoId
            """)
    List<ProdutoTabelaPrecoModel> findByTabelaPrecoIdComProduto(@Param("tabelaPrecoId") Long tabelaPrecoId);
    boolean existsByProduto_IdAndTabelaPreco_Id(Long produtoId, Long tabelaPrecoId);

}

