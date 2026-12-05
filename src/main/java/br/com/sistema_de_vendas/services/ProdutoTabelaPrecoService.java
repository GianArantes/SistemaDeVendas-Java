/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.DTOs.ProdutoTabelaPrecoDTO;
import br.com.sistema_de_vendas.DTOs.ProdutoTabelaPrecoResponseDTO;
import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.models.ProdutoTabelaPrecoModel;
import br.com.sistema_de_vendas.repositories.ProdutoRepository;
import br.com.sistema_de_vendas.repositories.ProdutoTabelaPrecoRepository;
import br.com.sistema_de_vendas.repositories.TabelaPrecoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoTabelaPrecoService {

    private final ProdutoTabelaPrecoRepository produtoTabelaPrecoRepository;
    private final ProdutoRepository produtoRepository;
    private final TabelaPrecoRepository tabelaPrecoRepository;

    @Transactional 
    public ProdutoTabelaPrecoModel cadastrar(ProdutoTabelaPrecoDTO dto) {
        validate(dto);
        ProdutoTabelaPrecoModel produtoTabelaPrecoModel = insereInfo(dto);
        produtoTabelaPrecoRepository.save(produtoTabelaPrecoModel);
        return produtoTabelaPrecoModel;
    }

    @Transactional 
    public Optional<ProdutoTabelaPrecoModel> atualizar(Long id, ProdutoTabelaPrecoDTO dto) {
        validate(dto);
        return produtoTabelaPrecoRepository.findById(id)
        .map(insereInfo -> {
            ProdutoTabelaPrecoModel model = insereInfo(dto);
            model.setId(id);
            return produtoTabelaPrecoRepository.save(model);
        });
                
    }  

    private ProdutoTabelaPrecoModel insereInfo(ProdutoTabelaPrecoDTO dto) {
        ProdutoTabelaPrecoModel model = new ProdutoTabelaPrecoModel();
        model.setPreco(dto.preco());
        model.setProduto(produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new BusinessException("Produto não encontrado")));
        model.setTabelaPreco(tabelaPrecoRepository.findById(dto.tabelaPrecoId())
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrada")));
        return model;
    }


    @Transactional (readOnly = true)
    public Optional<ProdutoTabelaPrecoResponseDTO> buscarPorId(Long id) {
        return produtoTabelaPrecoRepository.findById(id)
                .map(ProdutoTabelaPrecoResponseDTO::fromModel);
    }



    @Transactional (readOnly = true)
    public List<ProdutoTabelaPrecoResponseDTO> buscarPorIdTabelaPrecoId(Long id) {
        return produtoTabelaPrecoRepository.findByTabelaPrecoId(id)
                .stream()
                .map(ProdutoTabelaPrecoResponseDTO::fromModel)
                .toList();
    }


  @Transactional 
    public boolean deletar(Long id) {
        if (!produtoTabelaPrecoRepository.existsById(id)) {
            return false;
        }
        produtoTabelaPrecoRepository.deleteById(id);
        return true;
    }


    /**
     * Valida associações entre produto e tabela de preço.
     */
    public void validate(ProdutoTabelaPrecoDTO dto) {
        if (dto.produtoId() == null) {
            throw new BusinessException("produtoId é obrigatório");
        }
        if (dto.tabelaPrecoId() == null) {
            throw new BusinessException("tabelaPrecoId é obrigatório");
        }
        if (dto.preco() == null || dto.preco().compareTo(BigDecimal.ZERO) <  0) {
            throw new BusinessException("preco deve ser maior ou igual a zero");
        }
    }
}
