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

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.ProdutoTabelaPrecoDTO;
import br.com.sistema_de_vendas.models.ProdutoTabelaPrecoModel;
import br.com.sistema_de_vendas.repositories.ProdutoRepository;
import br.com.sistema_de_vendas.repositories.ProdutoTabelaPrecoRepository;
import br.com.sistema_de_vendas.repositories.TabelaPrecoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
/**
 * Classe ProdutoTabelaPrecoService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da
 * aplicação.
 */
public class ProdutoTabelaPrecoService {

    /**
     * Campo ou dependência usado pela classe; seu estado integra o comportamento do
     * objeto.
     */
    private final ProdutoTabelaPrecoRepository produtoTabelaPrecoRepository;
    /**
     * Campo ou dependência usado pela classe; seu estado integra o comportamento do
     * objeto.
     */
    private final ProdutoRepository produtoRepository;
    /**
     * Campo ou dependência usado pela classe; seu estado integra o comportamento do
     * objeto.
     */
    private final TabelaPrecoRepository tabelaPrecoRepository;

    @Transactional
    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou
     * transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração
     * solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das
     * dependências
     * antes de considerar o cenário concluído.
     */
    public ProdutoTabelaPrecoModel cadastrar(ProdutoTabelaPrecoDTO dto) {
        validate(dto);

        if (produtoTabelaPrecoRepository.existsByProduto_IdAndTabelaPreco_Id(dto.produtoId(), dto.tabelaPrecoId())) {
            throw new BusinessException("Este produto já está cadastrado nesta tabela de preço.");
        }
        ProdutoTabelaPrecoModel produtoTabelaPrecoModel = insereInfo(dto);
        produtoTabelaPrecoRepository.save(produtoTabelaPrecoModel);
        return produtoTabelaPrecoModel;
    }

    @Transactional
    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou
     * transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração
     * solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das
     * dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<ProdutoTabelaPrecoModel> atualizar(Long id, ProdutoTabelaPrecoDTO dto) {
        validate(dto);
        return produtoTabelaPrecoRepository.findById(id)
                .map(insereInfo -> {
                    ProdutoTabelaPrecoModel model = insereInfo(dto);

                    model.setId(id);
                    return produtoTabelaPrecoRepository.save(model);
                });

    }

    /**
     * Executa a responsabilidade de insereInfo.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou
     * transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração
     * solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das
     * dependências
     * antes de considerar o cenário concluído.
     */
    private ProdutoTabelaPrecoModel insereInfo(ProdutoTabelaPrecoDTO dto) {
        ProdutoTabelaPrecoModel model = new ProdutoTabelaPrecoModel();
        model.setPreco(dto.preco());
        model.setProduto(produtoRepository.findById(dto.produtoId())
                .orElseThrow(() -> new BusinessException("Produto não encontrado")));
        model.setTabelaPreco(tabelaPrecoRepository.findById(dto.tabelaPrecoId())
                .orElseThrow(() -> new BusinessException("Tabela de preço não encontrada")));
        if (dto.preco().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Preço inválido.");
        }
        return model;
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de buscarPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou
     * transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração
     * solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das
     * dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<ProdutoTabelaPrecoModel> buscarPorId(Long id) {
        return produtoTabelaPrecoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de buscarPorIdTabelaPrecoId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou
     * transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração
     * solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das
     * dependências
     * antes de considerar o cenário concluído.
     */
    public List<ProdutoTabelaPrecoModel> buscarPorIdTabelaPrecoId(Long id) {
        return produtoTabelaPrecoRepository.findByTabelaPrecoIdComProduto(id);
    }

    @Transactional
    /**
     * Executa a responsabilidade de deletar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou
     * transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração
     * solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das
     * dependências
     * antes de considerar o cenário concluído.
     */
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
        if (dto.preco() == null || dto.preco().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("preco deve ser maior ou igual a zero");
        }
    }
}
