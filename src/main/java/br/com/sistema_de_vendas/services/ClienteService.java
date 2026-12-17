/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.ClienteDTO;
import br.com.sistema_de_vendas.dtos.CnpjResponseDTO;
import br.com.sistema_de_vendas.dtos.EnderecoDTO;
import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.EnderecoModel;
import br.com.sistema_de_vendas.models.UsuarioModel;
import br.com.sistema_de_vendas.models.Enum.ClienteStatus;
import br.com.sistema_de_vendas.models.Enum.TipoPessoa;
import br.com.sistema_de_vendas.repositories.ClienteRepository;
import br.com.sistema_de_vendas.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ConsultaCnpjService consultaCnpj;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public ClienteModel cadastrar(ClienteDTO dto) {
        ClienteModel cliente = preparaClienteParaSalvar(dto);
        cliente.setUsuario(buscaUsuarioModel(dto.usuarioId()));
        return clienteRepository.save(cliente);
    }

    @Transactional
    public ClienteModel preCadastroPJ(String cnpj, String usuarioId) {

        CnpjResponseDTO dto = consultaCnpj.consultar(cnpj);

        ClienteModel model = toModel(dto, usuarioId);
        
        return clienteRepository.save(model);
    }

    @Transactional
    public ClienteModel atualizar(UUID id, ClienteDTO dto) {
        if (dto.tipoPessoa().equals(TipoPessoa.JURIDICA)) {
            validate(dto);
        }
        return clienteRepository.findById(id)
                .map(clienteExistente -> {
                    clienteExistente.setNomeOficial(dto.nomeOficial());
                    clienteExistente.setNomeFantasia(dto.nomeFantasia());
                    clienteExistente.setDocumento(dto.documento());
                    clienteExistente.setDataFundacao(dto.dataFundacao());
                    clienteExistente.setStatus(ClienteStatus.valueOf(dto.status()));
                    clienteExistente.setIe(dto.ie());
                    clienteExistente.setEmail(dto.email());
                    clienteExistente.setTelefone(dto.telefone());

                    // --- LÓGICA DE ENDEREÇOS ---

                    // 1. Sempre reconstruímos o de Registro como base
                    EnderecoModel novoReg = buildEnderecoModel(dto.enderecoRegistro());
                    clienteExistente.setEnderecoRegistro(novoReg);

                    // 2. Entrega: Verifica se é igual ao de Registro enviado no DTO
                    if (isEnderecoVazio(dto.enderecoEntrega())
                            || isMesmoEndereco(dto.enderecoRegistro(), dto.enderecoEntrega())) {
                        // Se for igual, aponta para a mesma instância do novoReg
                        clienteExistente.setEnderecoEntrega(novoReg);
                    } else {
                        // Se o vendedor mudou e agora é diferente, cria uma nova linha no banco
                        clienteExistente.setEnderecoEntrega(buildEnderecoModel(dto.enderecoEntrega()));
                    }

                    // 3. Cobrança: Mesma lógica
                    if (isEnderecoVazio(dto.enderecoCobranca())
                            || isMesmoEndereco(dto.enderecoRegistro(), dto.enderecoCobranca())) {
                        clienteExistente.setEnderecoCobranca(novoReg);
                    } else {
                        clienteExistente.setEnderecoCobranca(buildEnderecoModel(dto.enderecoCobranca()));
                    }

                    ClienteModel atualizado = clienteRepository.save(clienteExistente);
                    return atualizado;
                }).orElseThrow(() -> new BusinessException("Cliente não encontrado"));
    }

    private ClienteModel preparaClienteParaSalvar(ClienteDTO dto) {

        if (dto.tipoPessoa().equals(TipoPessoa.JURIDICA)) {
            validate(dto);
        }

        ClienteModel cliente = new ClienteModel();
        cliente.setNomeOficial(dto.nomeOficial());
        cliente.setNomeFantasia(dto.nomeFantasia());
        cliente.setDocumento(dto.documento());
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

        return cliente;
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

    @Transactional(readOnly = true)
    public List<ClienteModel> listar() {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public ClienteModel findById(UUID id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Cliente não encontrado"));
    }

    @Transactional(readOnly = true)
    public ClienteModel findByDocumento(String documento) {
        return clienteRepository.findByDocumento(documento).orElse(null);
    }

    @Transactional(readOnly = true)
    public boolean existsByDocumento(String documento) {
        return clienteRepository.existsByDocumento(documento);
    }

    @Transactional
    public boolean deletar(UUID id) {
        if (!clienteRepository.existsById(id)) {
            return false;
        }
        clienteRepository.deleteById(id);
        return true;
    }

    /**
     * Valida os dados de um cliente PJ antes de persistir.
     */
    public void validate(ClienteDTO dto) {
        assertNotBlank(dto.nomeOficial(), "nomeOficial");
        assertNotBlank(dto.documento(), "documento");
        assertNotBlank(dto.ie(), "ie");
        validateEnderecoDTO(dto.enderecoRegistro(), "enderecoRegistro");
        assertNotBlank(dto.email(), "email");
        assertEmail(dto.email(), "email");
        assertNotBlank(dto.telefone(), "telefone");
    }


    private ClienteModel toModel(CnpjResponseDTO consulta, String usuarioId) {
        ClienteModel model = new ClienteModel();
        
        model.setDocumento(consulta.cnpj());
        model.setNomeOficial(consulta.razaoSocial());
        model.setNomeFantasia(consulta.nomeFantasia());
        model.setDataFundacao(LocalDate.parse(consulta.dataAbertura()));
        model.setSituacaoCadastral(consulta.situacaoCadastral());

        EnderecoModel endereco = new EnderecoModel();

        endereco.setCep(consulta.cep());
        endereco.setLogradouro(consulta.logradouro());
        endereco.setNumero(consulta.numero());
        endereco.setComplemento(consulta.complemento());
        endereco.setBairro(consulta.bairro());
        endereco.setCidade(consulta.cidade());
        endereco.setEstado(consulta.uf());

        model.setEnderecoRegistro(endereco);

        model.setTipoPessoa(TipoPessoa.JURIDICA);
        model.setStatus(ClienteStatus.ATIVO);

        UsuarioModel usuario = usuarioRepository.findById(UUID.fromString(usuarioId)).orElseThrow(() -> new BusinessException("Usuário não encontrado!"));
        model.setUsuario(usuario);

        return model;
    }

    private UsuarioModel buscaUsuarioModel(UUID usuarioId){
        return usuarioRepository.findById(usuarioId).orElseThrow(() -> new BusinessException("Usuário não encontrado!"));
    }
}
