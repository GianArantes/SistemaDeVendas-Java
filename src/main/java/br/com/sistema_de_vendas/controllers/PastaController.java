/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import br.com.sistema_de_vendas.dtos.AtribuirPastaDTO;
import br.com.sistema_de_vendas.dtos.PastaDTO;
import br.com.sistema_de_vendas.dtos.PastaResponseDTO;
import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.services.PastaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pastas")
@RequiredArgsConstructor
/**
 * Classe PastaController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PastaController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PastaService pastaService;

    /**
     * Cria uma nova pasta vinculada ao criador informado.
     */
    @PostMapping
    /**
     * Executa a responsabilidade de criar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<PastaResponseDTO> criar(@RequestBody PastaDTO dto) {
        PastaModel criada = pastaService.criarPasta(dto.nome(), dto.descricao(), dto.criadorId());
        return ResponseEntity.status(HttpStatus.CREATED).body(PastaResponseDTO.fromModel(criada));
    }

    /**
     * Lista pastas visíveis para o usuário informado (todas para gestão/admin, apenas criadas por ele para demais).
     */
    @GetMapping
    /**
     * Executa a responsabilidade de listarPorUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<List<PastaResponseDTO>> listarPorUsuario(@RequestParam UUID usuarioId) {
        List<PastaResponseDTO> resposta = pastaService.listarPastasPorUsuario(usuarioId)
                .stream()
                .map(PastaResponseDTO::fromModel)
                .toList();
        return ResponseEntity.ok(resposta);
    }

    /**
     * Atribui manualmente uma pasta a outro usuário (exige solicitante com perfil de gestão ou admin).
     */
    @PostMapping("/{pastaId}/atribuir")
    /**
     * Executa a responsabilidade de atribuirUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<PastaResponseDTO> atribuirUsuario(
            @PathVariable Long pastaId,
            @RequestBody AtribuirPastaDTO dto) {
        PastaModel atualizada = pastaService.atribuirUsuario(
                pastaId,
                dto.usuarioAlvoId(),
                dto.solicitanteId()
        );
        return ResponseEntity.ok(PastaResponseDTO.fromModel(atualizada));
    }
}