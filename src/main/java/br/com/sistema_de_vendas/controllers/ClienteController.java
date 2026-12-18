/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.sistema_de_vendas.dtos.ClienteDTO;
import br.com.sistema_de_vendas.dtos.ClienteResponseDTO;
import br.com.sistema_de_vendas.services.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
/**
 * Classe ClienteController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ClienteController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ClienteService clienteService;

    /**
     * Cadastra um novo cliente após validações básicas.
     */
    @PostMapping
    /**
     * Executa a responsabilidade de cadastrarCliente.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ClienteResponseDTO> cadastrarCliente(@Valid @RequestBody ClienteDTO cliente) {

        return ResponseEntity.status(201).body(ClienteResponseDTO.fromModel(clienteService.cadastrar(cliente)));
    }

    /**
     * Retorna a lista completa de clientes cadastrados.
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
    public ResponseEntity<List<ClienteResponseDTO>> listar() {

        return ResponseEntity.ok(clienteService.listar()
                .stream()
                .map(ClienteResponseDTO::fromModel)
                .toList());
    }

    /**
     * Recupera um cliente pelo identificador UUID.
     */
    @GetMapping("/{id}")
    /**
     * Executa a responsabilidade de buscarPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ClienteResponseDTO> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(ClienteResponseDTO.fromModel(clienteService.findById(id)));
    }

    /**
     * Atualiza um cliente existente pelo seu ID.
     */
    @PutMapping("/{id}")
    /**
     * Executa a responsabilidade de atualizarCliente.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<ClienteResponseDTO> atualizarCliente(@Valid @PathVariable UUID id,
            @RequestBody ClienteDTO cliente) {

        return ResponseEntity.ok().body(ClienteResponseDTO.fromModel(clienteService.atualizar(id, cliente)));

    }

    /**
     * Remove um cliente pelo ID e retorna resposta sem conteúdo.
     */
    @DeleteMapping("/{id}")
    /**
     * Executa a responsabilidade de deletarCliente.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<Void> deletarCliente(@PathVariable UUID id) {
        return clienteService.deletar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

}

