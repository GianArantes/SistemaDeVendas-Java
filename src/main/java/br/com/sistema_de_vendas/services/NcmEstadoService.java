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
import br.com.sistema_de_vendas.dtos.NcmEstadoDTO;
import br.com.sistema_de_vendas.models.NcmEstadoModel;
import br.com.sistema_de_vendas.models.NcmModel;
import br.com.sistema_de_vendas.repositories.NcmEstadoRepository;
import br.com.sistema_de_vendas.repositories.NcmRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor 
/**
 * Classe NcmEstadoService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class NcmEstadoService {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final NcmRepository ncmRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final NcmEstadoRepository ncmEstadoRepository;

    @Transactional 
    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public NcmEstadoModel cadastrar(NcmEstadoDTO ncmEstado) {
        validate(ncmEstado);
        NcmEstadoModel ncmEstadoModel = new NcmEstadoModel();
        ncmEstadoModel.setNcm(ncmRepository.findById(ncmEstado.ncmId()).orElse(null));
        ncmEstadoModel.setEstado(ncmEstado.estado());
        ncmEstadoModel.setAliquota(ncmEstado.aliquota());
        ncmEstadoRepository.save(ncmEstadoModel);
        return ncmEstadoModel;
    }


    @Transactional 
    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<NcmEstadoModel> atualizar(UUID id, NcmEstadoDTO ncmEstado) {
        validate(ncmEstado);
        return ncmEstadoRepository.findById(id)
                .map(ncmEstadoModel -> {
                    ncmEstadoModel.setNcm(ncmRepository.findById(ncmEstado.ncmId()).orElse(null));
                    ncmEstadoModel.setEstado(ncmEstado.estado());
                    ncmEstadoModel.setAliquota(ncmEstado.aliquota());
                    return ncmEstadoRepository.save(ncmEstadoModel);
                });
    }


    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de buscarPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<NcmEstadoModel> buscarPorId(UUID id) {
        return ncmEstadoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de listar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<NcmEstadoModel> listar(UUID ncmId) {
        return ncmEstadoRepository.findByNcmIdOrderByEstadoAsc(ncmId);
    }

    @Transactional 
    /**
     * Executa a responsabilidade de deletar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public boolean deletar(UUID id) {
        if (!ncmEstadoRepository.existsById(id)) {
            return false;
        }
        ncmEstadoRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de buscarAliquota.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public NcmEstadoModel buscarAliquota(NcmModel ncm, String estado){

     return ncmEstadoRepository.findByNcmCodigoAndEstadoIgnoreCase(ncm.getCodigo(), estado)
            .orElseGet(() -> {
                NcmEstadoModel padrao = new NcmEstadoModel();
                padrao.setAliquota(BigDecimal.ZERO); // ajuste para 0, 0.0 ou o setter/tipo do seu model
                return padrao;
            });
    }


    /**
     * Valida os dados de alíquota de um NCM por estado.
     */
    public void validate(NcmEstadoDTO dto) {
        if (dto.ncmId() == null) {
            throw new BusinessException("ncmId não pode ser nulo");
        }
        assertValidUUID(dto.ncmId().toString(), "ncmId");
        assertNotBlank(dto.estado(), "estado");
        assertState(dto.estado());
        assertNonNegative(dto.aliquota(), "aliquota");
    }
}

