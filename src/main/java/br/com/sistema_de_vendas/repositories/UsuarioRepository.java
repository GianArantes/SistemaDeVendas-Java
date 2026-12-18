/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.repositories;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import br.com.sistema_de_vendas.models.UsuarioModel;

@Repository 
/**
 * Classe UsuarioRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface UsuarioRepository extends JpaRepository<UsuarioModel, UUID> {
    /**
     * Verifica se o email já está em uso por outro usuário.
     */
    boolean existsByEmail(String email);

    /**
     * Busca um usuário pelo seu email.
     */
    Optional<UsuarioModel> findByEmail(String email);

    @Query("SELECT t.usuario FROM TokenModel t WHERE t.token = :token")
    Optional<UsuarioModel> buscarUsuarioPorToken(@Param("token") String token);
}

