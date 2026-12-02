/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.DTOs.ProdutoCategoriaDTO;
import br.com.sistema_de_vendas.models.ProdutoCategoriaModel;
import br.com.sistema_de_vendas.repositories.ProdutoCategoriaRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProdutoCategoriaService {

    private final ProdutoCategoriaRepository produtoCategoriaRepository;

    @Transactional
    public ProdutoCategoriaModel cadastrar(ProdutoCategoriaDTO dto) {
        validate(dto);

        ProdutoCategoriaModel novoProdutoCategoria = new ProdutoCategoriaModel();
        novoProdutoCategoria.setNome(dto.nome());

        return produtoCategoriaRepository.save(novoProdutoCategoria);
    }

    @Transactional
    public Optional<ProdutoCategoriaModel> atualizar(Long id, ProdutoCategoriaDTO dto) {
        validate(dto);

        return produtoCategoriaRepository.findById(id)
                .map(categoriaExistente -> {
                    categoriaExistente.setNome(dto.nome());
                    return produtoCategoriaRepository.save(categoriaExistente);
                });
    }

    @Transactional(readOnly = true)
    public Optional<ProdutoCategoriaModel> buscarPorId(long id) {
        return produtoCategoriaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<ProdutoCategoriaModel> listar() {
        return produtoCategoriaRepository.findAll();
    }

    @Transactional
    public boolean deletar(long id) {
        if (!produtoCategoriaRepository.existsById(id)) {
            return false;
        }
        produtoCategoriaRepository.deleteById(id);
        return true;
    }

    /**
     * Valida o nome da categoria de produto.
     */
    public void validate(ProdutoCategoriaDTO dto) {
        assertNotBlank(dto.nome(), "nome");
    }
}
