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
/**
 * Classe TransportadoraController do pacote br.com.sistema_de_vendas.controllers.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class TransportadoraController {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final TransportadoraService transportadoraService;

    @PostMapping
    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<TransportadoraResponseDTO> cadastrar(@RequestBody TransportadoraDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transportadoraService.cadastrar(dto));
    }

    @GetMapping("/{id}")
    /**
     * Executa a responsabilidade de buscar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<TransportadoraResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(transportadoraService.findById(id));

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
    public ResponseEntity<TransportadoraResponseDTO> atualizar(@PathVariable Long id,
            @RequestBody TransportadoraDTO dto) {
        return ResponseEntity.ok(transportadoraService.atualizar(id, dto));
    }

    @GetMapping
    /**
     * Executa a responsabilidade de listar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ResponseEntity<List<TransportadoraResponseDTO>> listar() {
        return ResponseEntity.ok(transportadoraService.findAll());
    }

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
        transportadoraService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}

