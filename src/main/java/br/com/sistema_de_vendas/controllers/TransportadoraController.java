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

import br.com.sistema_de_vendas.dtos.TransportadoraDTO;
import br.com.sistema_de_vendas.dtos.TransportadoraResponseDTO;
import br.com.sistema_de_vendas.services.TransportadoraService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/transportadoras")
@RequiredArgsConstructor
public class TransportadoraController {

    private final TransportadoraService transportadoraService;

    @PostMapping
    public ResponseEntity<TransportadoraResponseDTO> cadastrar(@RequestBody TransportadoraDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transportadoraService.cadastrar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransportadoraResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(transportadoraService.findById(id));

    }

    @PutMapping("/{id}")
    public ResponseEntity<TransportadoraResponseDTO> atualizar(@PathVariable Long id,
            @RequestBody TransportadoraDTO dto) {
        return ResponseEntity.ok(transportadoraService.atualizar(id, dto));
    }

    @GetMapping
    public ResponseEntity<List<TransportadoraResponseDTO>> listar() {
        return ResponseEntity.ok(transportadoraService.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        transportadoraService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
