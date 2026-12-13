/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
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

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.TabelaPrecoDTO;
import br.com.sistema_de_vendas.dtos.TabelaPrecoResponseDTO;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.services.TabelaPrecoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/tabela-preco")
@AllArgsConstructor
public class TabelaPrecoController {

    private final TabelaPrecoService tabelaPrecoService;

    /**
     * Cria uma nova tabela de preços.
     */

    @PostMapping
    public ResponseEntity<TabelaPrecoModel> cadastrar(@RequestBody @Valid TabelaPrecoDTO dto) {
        TabelaPrecoModel model = tabelaPrecoService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(model);
    }

    /**
     * Atualiza os dados de uma tabela de preço existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TabelaPrecoModel> atualizar(@PathVariable Long id, @Valid @RequestBody TabelaPrecoDTO dto) {
        tabelaPrecoService.validate(dto);
        return tabelaPrecoService.atualizar(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Busca uma tabela de preço por seu identificador.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TabelaPrecoResponseDTO> buscarPorId(@PathVariable Long id) {

        return ResponseEntity.ok(tabelaPrecoService.buscarPorId(id)
                .map(TabelaPrecoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrado")));
    }

    /**
     * Retorna todas as tabelas de preço cadastradas.
     */
    @GetMapping("/listar")
    public ResponseEntity<List<TabelaPrecoResponseDTO>> listar() {
        return ResponseEntity.ok(
                 tabelaPrecoService.listar()
                .stream()
                .map(TabelaPrecoResponseDTO::fromModel)
                .collect(Collectors.toList()));
    }

    /**
     * Deleta uma tabela de preço pelo identificador.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tabelaPrecoService.deletar(id);
        return ResponseEntity.ok().build();
    }
}
