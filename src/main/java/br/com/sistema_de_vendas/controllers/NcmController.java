/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.dtos.NcmDTO;
import br.com.sistema_de_vendas.dtos.NcmResponseDTO;
import br.com.sistema_de_vendas.models.NcmModel;
import br.com.sistema_de_vendas.services.NcmService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/ncms")
@AllArgsConstructor
public class NcmController {

    private final NcmService ncmService;

    /**
     * Registra um novo NCM na base de dados.
     */
    @PostMapping
    public ResponseEntity<NcmModel> cadastrarNcm(@Valid @RequestBody NcmDTO ncm) {

        NcmModel salvo = ncmService.cadastrar(ncm);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);

    }

    /**
     * Atualiza um NCM existente pelo seu identificador.
     */
    @PutMapping("/{id}")
    public ResponseEntity<NcmModel> atualizarNcm(@PathVariable UUID id,
            NcmDTO ncm) {
        return ncmService.atualizar(id, ncm)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Retorna os dados de um NCM pelo id.
     */
    @GetMapping("/{id}")
    public ResponseEntity<NcmModel> getNcm(@PathVariable UUID id) {
        return ncmService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Lista todos os NCMs cadastrados.
     */
    @GetMapping("/listar")
    public ResponseEntity<List<NcmResponseDTO>> listarNcms() {
    
        return ResponseEntity.ok(ncmService.listar()
        .stream()
        .map(NcmResponseDTO::fromModel)
        .collect(Collectors.toList()));

    }

    /**
     * Remove um NCM pelo id.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarNcm(@PathVariable UUID id) {
        boolean removido = ncmService.deletar(id);
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
