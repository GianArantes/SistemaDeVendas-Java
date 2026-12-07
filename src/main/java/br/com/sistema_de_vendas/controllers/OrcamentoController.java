package br.com.sistema_de_vendas.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.DTOs.OrcamentoDTO;
import br.com.sistema_de_vendas.DTOs.OrcamentoResponseDTO;
import br.com.sistema_de_vendas.services.OrcamentoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orcamento")
public class OrcamentoController {

    private final OrcamentoService orcamentoService;

    @PostMapping
    public ResponseEntity<OrcamentoResponseDTO> cadastrar(@RequestBody OrcamentoDTO dto) {
        return ResponseEntity.ok(OrcamentoResponseDTO.fromModel(orcamentoService.cadastrar(dto)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrcamentoResponseDTO> buscar(@PathVariable Long id) {

        return ResponseEntity.ok(OrcamentoResponseDTO.fromModel(orcamentoService.buscarPorId(id)));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<OrcamentoResponseDTO>> listar() {

        return ResponseEntity.ok(orcamentoService.listar().stream()
                .map(OrcamentoResponseDTO::fromModel)
                .collect(Collectors.toList()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrcamentoResponseDTO> atualizar(@PathVariable Long id, @RequestBody OrcamentoDTO dto) {
        return ResponseEntity.ok(OrcamentoResponseDTO.fromModel(orcamentoService.atualizar(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return orcamentoService.deletar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
