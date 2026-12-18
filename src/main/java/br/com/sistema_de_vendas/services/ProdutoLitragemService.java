/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import org.springframework.stereotype.Service;

import br.com.sistema_de_vendas.dtos.ProdutoLitragemDTO;
import br.com.sistema_de_vendas.models.ProdutoLitragemModel;
import br.com.sistema_de_vendas.repositories.ProdutoLitragemRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor 
/**
 * Classe ProdutoLitragemService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoLitragemService {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoLitragemRepository produtoLitragemRepository;


    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ProdutoLitragemModel cadastrar(ProdutoLitragemDTO dto) {
        validate(dto);
        ProdutoLitragemModel model = new ProdutoLitragemModel();
        model.setNome(dto.nome());
        return produtoLitragemRepository.save(model);
    }

    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ProdutoLitragemModel atualizar(Long id, ProdutoLitragemDTO dto) {
        validate(dto);
        ProdutoLitragemModel model = produtoLitragemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto Litragem não encontrado"));
        model.setNome(dto.nome());
        return produtoLitragemRepository.save(model);
    }


    /**
     * Executa a responsabilidade de listar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<ProdutoLitragemModel> listar() {
        return produtoLitragemRepository.findAll();
    }

    /**
     * Executa a responsabilidade de findById.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<ProdutoLitragemModel> findById(Long id) {
        return produtoLitragemRepository.findById(id);
    }

    /**
     * Executa a responsabilidade de deletar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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

