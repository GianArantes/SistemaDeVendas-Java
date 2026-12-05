/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import org.springframework.stereotype.Service;

import br.com.sistema_de_vendas.DTOs.ProdutoLitragemDTO;
import br.com.sistema_de_vendas.models.ProdutoLitragemModel;
import br.com.sistema_de_vendas.repositories.ProdutoLitragemRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor 
public class ProdutoLitragemService {

    private final ProdutoLitragemRepository produtoLitragemRepository;


    public ProdutoLitragemModel cadastrar(ProdutoLitragemDTO dto) {
        validate(dto);
        ProdutoLitragemModel model = new ProdutoLitragemModel();
        model.setNome(dto.nome());
        return produtoLitragemRepository.save(model);
    }

    public ProdutoLitragemModel atualizar(Long id, ProdutoLitragemDTO dto) {
        validate(dto);
        ProdutoLitragemModel model = produtoLitragemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto Litragem não encontrado"));
        model.setNome(dto.nome());
        return produtoLitragemRepository.save(model);
    }


    public List<ProdutoLitragemModel> listar() {
        return produtoLitragemRepository.findAll();
    }

    public Optional<ProdutoLitragemModel> findById(Long id) {
        return produtoLitragemRepository.findById(id);
    }

    public boolean deletar(Long id) {
        if (produtoLitragemRepository.existsById(id)) {
            produtoLitragemRepository.deleteById(id);
            return true;
        }
        return false;
    }



    /**
     * Valida o nome da litragem de produto.
     */
    public void validate(ProdutoLitragemDTO dto) {
        assertNotBlank(dto.nome(), "nome");
    }
}
