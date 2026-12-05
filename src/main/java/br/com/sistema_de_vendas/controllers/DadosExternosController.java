package br.com.sistema_de_vendas.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.sistema_de_vendas.DTOs.ClienteCnpjResponseDTO;
import br.com.sistema_de_vendas.services.ConsultaCnpjService;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/dados-externos")
@RequiredArgsConstructor 
public class DadosExternosController {

    private final ConsultaCnpjService consultaCnpjService;

    @GetMapping("/cnpj/{cnpj}")
    public ResponseEntity<ClienteCnpjResponseDTO> buscarPorCnpj(@PathVariable String cnpj) {
        ClienteCnpjResponseDTO dados = consultaCnpjService.consultar(cnpj);
        return ResponseEntity.ok(dados);
    }



}
