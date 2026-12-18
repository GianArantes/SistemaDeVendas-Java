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
import br.com.sistema_de_vendas.dtos.ProdutoDTO;
import br.com.sistema_de_vendas.dtos.ProdutoResponseDTO;
import br.com.sistema_de_vendas.models.ProdutoModel;
import br.com.sistema_de_vendas.services.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
/**
 * Classe ProdutoController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoService produtoService;

    /**
     * Cadastra um novo produto com suas referências de NCM, categoria e litragem.
     */
    @PostMapping
    /**
     * Executa a responsabilidade de cadastrarProduto.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoModel> cadastrarProduto(@Valid @RequestBody ProdutoDTO produtoDto) {
        ProdutoModel salvo = produtoService.cadastrar(produtoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    /**
     * Atualiza os dados de um produto existente.
     */
    @PutMapping("/{id}")
    /**
     * Executa a responsabilidade de atualizarProduto.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoModel> atualizarProduto(
            @PathVariable long id,
            @Valid @RequestBody ProdutoDTO produtoDto) {
        return produtoService.atualizar(id, produtoDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Recupera um produto pelo seu identificador.
     */
    @GetMapping("/{id}")
    /**
     * Executa a responsabilidade de getProduto.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoResponseDTO> getProduto(@PathVariable long id) {
        ProdutoResponseDTO produto = produtoService.buscarPorId(id)
                .map(ProdutoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        return ResponseEntity.ok(produto);
    }

    /**
     * Retorna todos os produtos cadastrados.
     */
    @GetMapping("/listar")
    /**
     * Executa a responsabilidade de listarProdutos.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<List<ProdutoResponseDTO>> listarProdutos() {

        return ResponseEntity.ok(produtoService.listarTodos()
                .stream()
                .map(ProdutoResponseDTO::fromModel)
                .collect(Collectors.toList()));
    }

    /**
     * Exclui um produto pelo seu identificador.
     */
    @DeleteMapping("/{id}")
    /**
     * Executa a responsabilidade de deletarProduto.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<Void> deletarProduto(@PathVariable long id) {
        boolean removido = produtoService.deletar(id);
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}