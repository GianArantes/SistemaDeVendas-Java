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
public class PrazoController {

    private final PrazoService prazoService;

    @PostMapping
    public ResponseEntity<PrazoResponseDTO> salvar(@RequestBody PrazoInputDTO dto) {
        PrazoResponseDTO criado = prazoService.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<PrazoResponseDTO>> buscarTodos() {
        return ResponseEntity.ok(prazoService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrazoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(prazoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrazoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody PrazoInputDTO dto) {
        return ResponseEntity.ok(prazoService.atualizar(id, dto));
    }
}