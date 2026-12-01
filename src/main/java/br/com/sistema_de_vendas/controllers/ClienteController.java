/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.sistema_de_vendas.DTOs.ClienteDTO;
import br.com.sistema_de_vendas.DTOs.EnderecoDTO;
import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.EnderecoModel;
import br.com.sistema_de_vendas.models.Enum.ClienteStatus;
import br.com.sistema_de_vendas.repositories.ClienteRepository;
import br.com.sistema_de_vendas.services.ClienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ClienteService clienteService;

    /**
     * Cadastra um novo cliente após validações básicas.
     */
    @PostMapping
    public ResponseEntity<ClienteModel> cadastrarCliente(@Valid @RequestBody ClienteDTO cliente) {
        return ResponseEntity.status(201).body(clienteRepository.save(preparaClienteParaSalvar(cliente)));
    }

    private ClienteModel preparaClienteParaSalvar(ClienteDTO dto) {
        //System.out.println(dto);
        clienteService.validate(dto);
        ClienteModel cliente = new ClienteModel();
        cliente.setRazaoSocial(dto.razaoSocial());
        cliente.setNomeFantasia(dto.nomeFantasia());
        cliente.setCnpj(dto.cnpj());
        cliente.setDataFundacao(dto.dataFundacao());
        cliente.setIe(dto.ie());
        cliente.setEmail(dto.email());
        cliente.setTelefone(dto.telefone());
        

        // Criamos a instância do endereço principal

        EnderecoModel principal = buildEnderecoModel(dto.enderecoRegistro());

        cliente.setEnderecoRegistro(principal);

        // Verificamos o de Entrega
        if (isMesmoEndereco(dto.enderecoRegistro(), dto.enderecoEntrega())) {
            cliente.setEnderecoEntrega(principal); // REUSA A INSTÂNCIA
        } else {
            cliente.setEnderecoEntrega(buildEnderecoModel(dto.enderecoEntrega())); // CRIA NOVA
        }

        // Verificamos o de Cobrança
        if (isMesmoEndereco(dto.enderecoRegistro(), dto.enderecoCobranca())) {
            cliente.setEnderecoCobranca(principal); // REUSA A INSTÂNCIA
        } else {
            cliente.setEnderecoCobranca(buildEnderecoModel(dto.enderecoCobranca())); // CRIA NOVA
        }

        if (dto.status() != null && !dto.status().isBlank()) {
            cliente.setStatus(ClienteStatus.valueOf(dto.status()));
        } else {
            cliente.setStatus(ClienteStatus.ATIVO);
        }
        System.out.println(cliente);
        return cliente;
    }

    /**
     * Retorna um boolean informando se os endereços são iguais ou não.
     */

    private boolean isMesmoEndereco(EnderecoDTO a, EnderecoDTO b) {
        if (b == null || b.cep() == null || b.cep().isBlank())
            return true; // Se vazio, assume igual
        return a.cep().equals(b.cep()) && a.numero().equals(b.numero());
    }

    /**
     * Retorna um boolean informando se o endereço é nulo ou vazio.
     */

    private boolean isEnderecoVazio(EnderecoDTO dto) {
        // Um endereço é considerado vazio se o DTO for nulo ou se o CEP/Logradouro não
        // foram digitados
        return dto == null ||
                dto.cep() == null || dto.cep().isBlank() ||
                dto.logradouro() == null || dto.logradouro().isBlank();
    }

    /**
     * Retorna a lista completa de clientes cadastrados.
     */
    @GetMapping("/listar")
    public Iterable<ClienteModel> listarClientes() {
        return clienteRepository.findAll();
    }

    /**
     * Recupera um cliente pelo identificador UUID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ClienteModel> buscarPorId(@PathVariable UUID id) {
        return clienteRepository.findById(id)
                .map(cliente -> ResponseEntity.ok().body(cliente))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Atualiza um cliente existente pelo seu ID.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ClienteModel> atualizarCliente(@Valid @PathVariable UUID id,
            @RequestBody ClienteDTO cliente) {
        clienteService.validate(cliente);
        return clienteRepository.findById(id)
                .map(clienteExistente -> {
                    clienteExistente.setRazaoSocial(cliente.razaoSocial());
                    clienteExistente.setNomeFantasia(cliente.nomeFantasia());
                    clienteExistente.setCnpj(cliente.cnpj());
                    clienteExistente.setDataFundacao(cliente.dataFundacao());
                    clienteExistente.setStatus(ClienteStatus.valueOf(cliente.status()));
                    clienteExistente.setIe(cliente.ie());
                    clienteExistente.setEmail(cliente.email());
                    clienteExistente.setTelefone(cliente.telefone());

                    // --- LÓGICA DE ENDEREÇOS ---

                    // 1. Sempre reconstruímos o de Registro como base
                    EnderecoModel novoReg = buildEnderecoModel(cliente.enderecoRegistro());
                    clienteExistente.setEnderecoRegistro(novoReg);

                    // 2. Entrega: Verifica se é igual ao de Registro enviado no DTO
                    if (isEnderecoVazio(cliente.enderecoEntrega())
                            || isMesmoEndereco(cliente.enderecoRegistro(), cliente.enderecoEntrega())) {
                        // Se for igual, aponta para a mesma instância do novoReg
                        clienteExistente.setEnderecoEntrega(novoReg);
                    } else {
                        // Se o vendedor mudou e agora é diferente, cria uma nova linha no banco
                        clienteExistente.setEnderecoEntrega(buildEnderecoModel(cliente.enderecoEntrega()));
                    }

                    // 3. Cobrança: Mesma lógica
                    if (isEnderecoVazio(cliente.enderecoCobranca())
                            || isMesmoEndereco(cliente.enderecoRegistro(), cliente.enderecoCobranca())) {
                        clienteExistente.setEnderecoCobranca(novoReg);
                    } else {
                        clienteExistente.setEnderecoCobranca(buildEnderecoModel(cliente.enderecoCobranca()));
                    }

                    ClienteModel atualizado = clienteRepository.save(clienteExistente);
                    return ResponseEntity.ok().body(atualizado);
                }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * Remove um cliente pelo ID e retorna resposta sem conteúdo.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable UUID id) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    clienteRepository.deleteById(id);
                    return ResponseEntity.noContent().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }

    private EnderecoModel buildEnderecoModel(EnderecoDTO endereco) {
        if (isEnderecoVazio(endereco)) {
            return null; // Ou retorne um novo EnderecoModel() vazio, dependendo da sua regra
        }
        EnderecoModel model = new EnderecoModel();
        model.setLogradouro(endereco.logradouro());
        model.setNumero(endereco.numero());
        model.setComplemento(endereco.complemento());
        model.setCep(endereco.cep());
        model.setBairro(endereco.bairro());
        model.setCidade(endereco.cidade());
        model.setEstado(endereco.estado());
        return model;
    }

}
