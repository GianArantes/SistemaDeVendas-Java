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

import br.com.sistema_de_vendas.dtos.ProdutoCategoriaDTO;
import br.com.sistema_de_vendas.models.ProdutoCategoriaModel;
import br.com.sistema_de_vendas.services.ProdutoCategoriaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/categorias")
@AllArgsConstructor
public class ProdutoCategoriaController {

    private final ProdutoCategoriaService produtoCategoriaService;

    /**
     * Cadastra uma nova categoria de produto.
     */
    @PostMapping
    public ResponseEntity<ProdutoCategoriaModel> cadastrarProdutoCategoria(
            @Valid @RequestBody ProdutoCategoriaDTO produtoCategoria) {
        ProdutoCategoriaModel salvo = produtoCategoriaService.cadastrar(produtoCategoria);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    /**
     * Atualiza um nome de categoria existente.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoCategoriaModel> atualizarProdutoCategoria(@PathVariable Long id,
            ProdutoCategoriaDTO produtoCategoria) {
        produtoCategoriaService.validate(produtoCategoria);
        return produtoCategoriaService.atualizar(id, produtoCategoria)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Retorna todas as categorias de produto cadastradas.
     */
    @GetMapping("/listar")
    public ResponseEntity<List<ProdutoCategoriaModel>> listarProdutoCategoria() {
        return ResponseEntity.ok(produtoCategoriaService.listar());
    }

    /**
     * Busca uma categoria pelo seu identificador.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoCategoriaModel> getProdutoCategoria(@PathVariable long id) {
        return produtoCategoriaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Remove uma categoria pelo identificador se existir.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProdutoCategoria(@PathVariable long id) {
        boolean removido = produtoCategoriaService.deletar(id);
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}
