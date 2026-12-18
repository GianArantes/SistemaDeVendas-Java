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
import br.com.sistema_de_vendas.dtos.ProdutoTabelaPrecoDTO;
import br.com.sistema_de_vendas.dtos.ProdutoTabelaPrecoResponseDTO;
import br.com.sistema_de_vendas.services.ProdutoTabelaPrecoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/produto-tabela-preco")
@AllArgsConstructor
/**
 * Classe ProdutoTabelaPrecoController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoTabelaPrecoController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoTabelaPrecoService produtoTabelaPrecoService;

    /**
     * Associa um produto a uma tabela de preço e salva a relação.
     */
    @PostMapping
    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoTabelaPrecoResponseDTO> cadastrar(@Valid @RequestBody ProdutoTabelaPrecoDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProdutoTabelaPrecoResponseDTO.fromModel(produtoTabelaPrecoService.cadastrar(dto)));

    }

    /**
     * Atualiza uma associação de produto e tabela de preço existente.
     */
    @PutMapping("/{id}")
    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoTabelaPrecoResponseDTO> atualizar(@PathVariable Long id,
            @Valid @RequestBody ProdutoTabelaPrecoDTO dto) {

        return ResponseEntity.ok(produtoTabelaPrecoService.atualizar(id, dto)
                .map(ProdutoTabelaPrecoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Produto não encontrado na tabela de Preço")));

    }

    /**
     * Recupera uma entrada de preço de produto pelo id.
     */
    @GetMapping("/{id}")
    /**
     * Executa a responsabilidade de getProdutoTabelaPreco.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ProdutoTabelaPrecoResponseDTO> getProdutoTabelaPreco(@PathVariable Long id) {

        return ResponseEntity.ok(produtoTabelaPrecoService.buscarPorId(id)
                .map(ProdutoTabelaPrecoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("Produto não encontrado na tabela de Preço")));
    }

    /**
     * Lista todas as associações entre produtos e tabelas de preço.
     */
    @GetMapping("/listar/{id}")
    /**
     * Executa a responsabilidade de listar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<ProdutoTabelaPrecoResponseDTO> listar(@PathVariable Long id) {
        return produtoTabelaPrecoService.buscarPorIdTabelaPrecoId(id)
                .stream()
                .map(ProdutoTabelaPrecoResponseDTO::fromModel)
                .collect(Collectors.toList());
    }

    /**
     * Exclui a associação de preço de produto indicada pelo id.
     */
    @DeleteMapping("/{id}")
    /**
     * Executa a responsabilidade de deletar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removido = produtoTabelaPrecoService.deletar(id);
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}

