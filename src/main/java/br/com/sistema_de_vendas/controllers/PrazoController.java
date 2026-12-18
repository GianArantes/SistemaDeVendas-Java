/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.dtos.PrazoInputDTO;
import br.com.sistema_de_vendas.dtos.PrazoResponseDTO;
import br.com.sistema_de_vendas.services.PrazoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/prazos")
@RequiredArgsConstructor
/**
 * Classe PrazoController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PrazoController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PrazoService prazoService;

    @PostMapping
    /**
     * Executa a responsabilidade de salvar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<PrazoResponseDTO> salvar(@RequestBody PrazoInputDTO dto) {
        PrazoResponseDTO criado = prazoService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping
    /**
     * Executa a responsabilidade de buscarTodos.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<List<PrazoResponseDTO>> buscarTodos() {
        return ResponseEntity.ok(prazoService.buscarTodos());
    }

    @GetMapping("/{id}")
    /**
     * Executa a responsabilidade de buscarPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<PrazoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(prazoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<PrazoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody PrazoInputDTO dto) {
        return ResponseEntity.ok(prazoService.atualizar(id, dto));
    }
}