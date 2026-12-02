/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.DTOs.NcmDTO;
import br.com.sistema_de_vendas.models.NcmModel;
import br.com.sistema_de_vendas.repositories.NcmRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NcmService {

    private final NcmRepository ncmRepository;

    @Transactional
    public NcmModel cadastrar(NcmDTO dto) {
        validate(dto);
        NcmModel ncmModel = new NcmModel();
        ncmModel.setCodigo(dto.codigo());
        ncmModel.setDescricao(dto.descricao());
        return ncmRepository.save(ncmModel);
    }

    @Transactional
    public Optional<NcmModel> atualizar(UUID id, NcmDTO dto) {
        validate(dto);
        return ncmRepository.findById(id)
                .map(ncmModel -> {
                    ncmModel.setCodigo(dto.codigo());
                    ncmModel.setDescricao(dto.descricao());
                    return ncmRepository.save(ncmModel);
                });
    }

    @Transactional(readOnly = true)
    public Optional<NcmModel> buscarPorId(UUID id) {
        return ncmRepository.findById(id);
    }


    @Transactional(readOnly = true)
    public List<NcmModel> listar() {
        return ncmRepository.findAll();
    }

    @Transactional 
    public boolean deletar(UUID id) {
        if (!ncmRepository.existsById(id)) {
            return false;
        }
        ncmRepository.deleteById(id);
        return true;
    }



    /**
     * Valida o código e a descrição de um NCM.
     */
    public void validate(NcmDTO dto) {
        assertNotBlank(dto.codigo(), "codigo");
        assertNcm(dto.codigo());
        assertNotBlank(dto.descricao(), "descricao");
    }
}
