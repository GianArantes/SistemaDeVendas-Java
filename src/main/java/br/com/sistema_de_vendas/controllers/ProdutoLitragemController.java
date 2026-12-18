/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.dtos.ProdutoLitragemDTO;
import br.com.sistema_de_vendas.models.ProdutoLitragemModel;
import br.com.sistema_de_vendas.services.ProdutoLitragemService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/litragem")
@AllArgsConstructor
/**
 * Classe ProdutoLitragemController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoLitragemController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final  ProdutoLitragemService produtoLitragemService;

    /**
     * Grava uma nova litragem de produto.
     */
    @PostMapping
    /**
     * Executa a responsabilidade de cadastrarProdutoLitragem.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoLitragemModel> cadastrarProdutoLitragem(
            @Valid @RequestBody ProdutoLitragemDTO produtoLitragem) {
        ProdutoLitragemModel salvo = produtoLitragemService.cadastrar(produtoLitragem);
        return ResponseEntity.status(201).body(salvo);
    }

    /**
     * Atualiza o nome de uma litragem existente.
     */
    @PutMapping("/{id}")
    /**
     * Executa a responsabilidade de atualizarProdutoLitragem.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoLitragemModel> atualizarProdutoLitragem(@PathVariable Long id,
            @Valid @RequestBody ProdutoLitragemDTO produtoLitragem) {
        ProdutoLitragemModel salvo = produtoLitragemService.atualizar(id, produtoLitragem);
        return ResponseEntity.ok().body(salvo);
    }

    /**
     * Lista todas as litragems de produto existentes.
     */
    @GetMapping("/listar")
    /**
     * Executa a responsabilidade de listar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<ProdutoLitragemModel> listar() {
        return produtoLitragemService.listar();
    }

    /**
     * Busca uma litragem pelo identificador.
     */
    @GetMapping("/{id}")
    /**
     * Executa a responsabilidade de get.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoLitragemModel> get(@PathVariable Long id) {
             return produtoLitragemService.findById(id)
                .map(modelo -> ResponseEntity.ok().body(modelo))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Exclui uma litragem pelo seu ID.
     */
    @DeleteMapping("/{id}")
    /**
     * Executa a responsabilidade de deletarProdutoLitragem.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<Void> deletarProdutoLitragem(@PathVariable Long id) {
        return produtoLitragemService.deletar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

}

