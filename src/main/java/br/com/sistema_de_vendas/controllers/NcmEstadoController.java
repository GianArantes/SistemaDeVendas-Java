/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.UUID;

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
import br.com.sistema_de_vendas.dtos.NcmEstadoDTO;
import br.com.sistema_de_vendas.dtos.NcmEstadoResponseDTO;
import br.com.sistema_de_vendas.models.NcmEstadoModel;
import br.com.sistema_de_vendas.services.NcmEstadoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/ncms-estados")
@AllArgsConstructor
/**
 * Classe NcmEstadoController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class NcmEstadoController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final NcmEstadoService ncmEstadoService;

    /**
     * Cadastra um estado de NCM com alíquota e referência ao NCM.
     */
    @PostMapping
    /**
     * Executa a responsabilidade de cadastrarNcmEstado.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<NcmEstadoModel> cadastrarNcmEstado(@Valid @RequestBody NcmEstadoDTO ncmEstado) {
        NcmEstadoModel salvo = ncmEstadoService.cadastrar(ncmEstado);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    /**
     * Atualiza um registro de NCM por estado.
     */
    @PutMapping("/{id}")
    /**
     * Executa a responsabilidade de atualizarNcmEstado.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<NcmEstadoModel> atualizarNcmEstado(@Valid @PathVariable UUID id,
            @RequestBody NcmEstadoDTO ncmEstado) {
        return ncmEstadoService.atualizar(id, ncmEstado)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Remove um registro de NCM por estado.
     */
    @DeleteMapping("/{id}")
    /**
     * Executa a responsabilidade de deletarUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<Void> deletarUsuario(@PathVariable UUID id) {
        return ncmEstadoService.deletar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    /**
     * Recupera um registro de NCM por seu id.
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
    public ResponseEntity<NcmEstadoResponseDTO> buscarPorId(@PathVariable UUID id) {

        return ResponseEntity.ok(ncmEstadoService.buscarPorId(id)
                .map(NcmEstadoResponseDTO::fromModel)
                .orElseThrow(() -> new BusinessException("NcmEstado não encontrado")));
    }

    /**
     * Lista todos os estados de um NCM ordenados por nome do estado.
     */
    @GetMapping("/listar/{id}")
    /**
     * Executa a responsabilidade de listarNcmsEstados.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<List<NcmEstadoResponseDTO>> listarNcmsEstados(@PathVariable UUID id) {

        return ResponseEntity.ok(ncmEstadoService.listar(id)
                .stream()
                .map(NcmEstadoResponseDTO::fromModel)
                .toList());
    }
}

