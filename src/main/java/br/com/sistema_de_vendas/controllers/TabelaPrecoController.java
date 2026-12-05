/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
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
import br.com.sistema_de_vendas.DTOs.TabelaPrecoDTO;
import br.com.sistema_de_vendas.DTOs.TabelaPrecoResponseDTO;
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
        return tabelaPrecoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    /**
     * Retorna todas as tabelas de preço cadastradas.
     */
    @GetMapping("/listar")
    public ResponseEntity<List<TabelaPrecoResponseDTO>> listar() { 
        return ResponseEntity.ok(tabelaPrecoService.listarTodos());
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
