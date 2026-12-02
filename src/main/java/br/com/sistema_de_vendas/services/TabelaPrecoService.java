/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import br.com.sistema_de_vendas.DTOs.TabelaPrecoDTO;
import br.com.sistema_de_vendas.Exception.ValidationException;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.Enum.TabelaStatus;
import br.com.sistema_de_vendas.repositories.TabelaPrecoRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor 
public class TabelaPrecoService {


    private final TabelaPrecoRepository tabelaPrecoRepository;

    @Transactional 
    public TabelaPrecoModel cadastrar(TabelaPrecoDTO dto) {
        validate(dto);
        TabelaPrecoModel model = new TabelaPrecoModel();
        model.setNomeTabela(dto.nomeTabela());
        model.setDataCriacao(dto.dataCriacao());
        model.setStatus(resolverStatusNaCriacao(dto.status()));
        return tabelaPrecoRepository.save(model);
    }

    public Optional<TabelaPrecoModel> atualizar(UUID id, TabelaPrecoDTO dto) {
        validate(dto);
        return tabelaPrecoRepository.findById(id)
        .map(tabelaExistente -> {
            tabelaExistente.setNomeTabela(dto.nomeTabela());
            tabelaExistente.setDataCriacao(dto.dataCriacao());
            tabelaExistente.setStatus(TabelaStatus.valueOf(dto.status().toUpperCase()));
            return tabelaPrecoRepository.save(tabelaExistente);
        });
    }

    @Transactional(readOnly = true)
    public Optional<TabelaPrecoModel> buscarPorId(UUID id) {
        return tabelaPrecoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<TabelaPrecoModel> listarTodos() {
        return tabelaPrecoRepository.findAll();
    }

    @Transactional
    public boolean deletar(UUID id) {
        if(!tabelaPrecoRepository.existsById(id)) {
            return false;
        }
        tabelaPrecoRepository.deleteById(id);
        return true;
    }


    /**
     * Valida os dados de uma tabela de preço antes de salvar.
     */
    public void validate(TabelaPrecoDTO dto) {
        assertNotBlank(dto.nomeTabela(), "nomeTabela");
        if (dto.dataCriacao() == null) {
            throw new ValidationException("dataCriacao é obrigatória");
        }
        assertNotBlank(dto.status(), "status");
        assertValidEnum(dto.status(), TabelaStatus.class, "status");
    }


   private TabelaStatus resolverStatusNaCriacao(String status) {
        if (status == null || status.isBlank()) {
            return TabelaStatus.ATIVO;
        }
        String normalizado = status.trim().toUpperCase();
        assertValidEnum(normalizado, TabelaStatus.class, "status");
        return TabelaStatus.valueOf(normalizado);
    }

}
