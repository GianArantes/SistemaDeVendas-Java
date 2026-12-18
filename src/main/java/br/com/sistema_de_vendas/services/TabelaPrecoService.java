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
import br.com.sistema_de_vendas.dtos.TabelaPrecoDTO;
import br.com.sistema_de_vendas.models.ProdutoModel;
import br.com.sistema_de_vendas.models.ProdutoTabelaPrecoModel;
import br.com.sistema_de_vendas.models.TabelaPrecoModel;
import br.com.sistema_de_vendas.models.Enum.TabelaStatus;
import br.com.sistema_de_vendas.repositories.ProdutoTabelaPrecoRepository;
import br.com.sistema_de_vendas.repositories.TabelaPrecoRepository;
import lombok.RequiredArgsConstructor;

import static br.com.sistema_de_vendas.services.ValidationUtils.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor 
/**
 * Classe TabelaPrecoService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class TabelaPrecoService {


    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final TabelaPrecoRepository tabelaPrecoRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoTabelaPrecoRepository produtoTabelaPrecoRepository;

    @Transactional 
    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public TabelaPrecoModel cadastrar(TabelaPrecoDTO dto) {
        validate(dto);
        TabelaPrecoModel model = new TabelaPrecoModel();
        model.setNomeTabela(dto.nomeTabela());
        model.setDataCriacao(LocalDate.now());
        model.setStatus(resolverStatusNaCriacao(dto.status()));
        return tabelaPrecoRepository.save(model);
    }

    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public Optional<TabelaPrecoModel> atualizar(Long id, TabelaPrecoDTO dto) {
        validate(dto);
        return tabelaPrecoRepository.findById(id)
        .map(tabelaExistente -> {
            tabelaExistente.setNomeTabela(dto.nomeTabela());
            tabelaExistente.setStatus(TabelaStatus.valueOf(dto.status().toUpperCase()));
            return tabelaPrecoRepository.save(tabelaExistente);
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
    public Optional<TabelaPrecoModel> buscarPorId(Long id) {
        return tabelaPrecoRepository.findById(id);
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
    public List<TabelaPrecoModel> listar() {
        return tabelaPrecoRepository.findAll();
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
    public boolean deletar(Long id) {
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
        if (dto.status() != null && !dto.status().isBlank()) {
            String normalizado = dto.status().trim().toUpperCase();
            assertValidEnum(normalizado, TabelaStatus.class, "status");
        }

    }

    /**
     * Executa a responsabilidade de buscarItem.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ProdutoTabelaPrecoModel buscarItem(TabelaPrecoModel tabelaPreco, ProdutoModel produto) {
        return produtoTabelaPrecoRepository.findByTabelaPrecoIdAndProdutoId(tabelaPreco.getId(), produto.getId())
                .orElseThrow(() -> new BusinessException(
                        "Produto " + produto.getId() + " não encontrado na tabela de preço " + tabelaPreco.getId()
                ));
    }

   /**
    * Executa a responsabilidade de resolverStatusNaCriacao.
    *
    * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
    * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
    * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
    * antes de considerar o cenário concluído.
    */
   private TabelaStatus resolverStatusNaCriacao(String status) {
        if (status == null || status.isBlank()) {
            return TabelaStatus.ATIVO;
        }
        String normalizado = status.trim().toUpperCase();
        assertValidEnum(normalizado, TabelaStatus.class, "status");
        return TabelaStatus.valueOf(normalizado);
    }

}

