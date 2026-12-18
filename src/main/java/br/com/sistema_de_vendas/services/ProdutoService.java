/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.Exception.ValidationException;
import br.com.sistema_de_vendas.dtos.ProdutoDTO;
import br.com.sistema_de_vendas.models.NcmModel;
import br.com.sistema_de_vendas.models.ProdutoCategoriaModel;
import br.com.sistema_de_vendas.models.ProdutoLitragemModel;
import br.com.sistema_de_vendas.models.ProdutoModel;
import br.com.sistema_de_vendas.repositories.NcmRepository;
import br.com.sistema_de_vendas.repositories.ProdutoCategoriaRepository;
import br.com.sistema_de_vendas.repositories.ProdutoLitragemRepository;
import br.com.sistema_de_vendas.repositories.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import static br.com.sistema_de_vendas.services.ValidationUtils.*;

@Service
@RequiredArgsConstructor
/**
 * Classe ProdutoService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class ProdutoService {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoRepository produtoRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final NcmRepository ncmRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoCategoriaRepository categoriaRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ProdutoLitragemRepository litragemRepository;

    @Transactional
    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public ProdutoModel cadastrar(ProdutoDTO dto) {
        validate(dto);

        NcmModel ncm = buscarNcm(dto.ncmId());
        ProdutoCategoriaModel categoria = buscarCategoria(dto.categoriaId());
        ProdutoLitragemModel litragem = buscarLitragem(dto.litragemId());

        ProdutoModel novoProduto = new ProdutoModel();
        aplicarDados(novoProduto, dto, ncm, categoria, litragem);

        return produtoRepository.save(novoProduto);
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
    public Optional<ProdutoModel> atualizar(long id, ProdutoDTO dto) {
        validate(dto);

        return produtoRepository.findById(id)
                .map(produtoExistente -> {
                    NcmModel ncm = buscarNcm(dto.ncmId());
                    ProdutoCategoriaModel categoria = buscarCategoria(dto.categoriaId());
                    ProdutoLitragemModel litragem = buscarLitragem(dto.litragemId());

                    aplicarDados(produtoExistente, dto, ncm, categoria, litragem);
                    return produtoRepository.save(produtoExistente);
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
    public Optional<ProdutoModel> buscarPorId(long id) {
        return produtoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    /**
     * Executa a responsabilidade de listarTodos.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<ProdutoModel> listarTodos() {
        return produtoRepository.findAll();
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
    public boolean deletar(long id) {
        if (!produtoRepository.existsById(id)) {
            return false;
        }
        produtoRepository.deleteById(id);
        return true;
    }

    /**
     * Valida os campos obrigatórios e formatos de um produto.
     */
    public void validate(ProdutoDTO dto) {
        if (dto == null) {
            throw new ValidationException("Dados do produto são obrigatórios");
        }
        assertNotBlank(dto.nome(), "nome");
        assertNotBlank(dto.refNf(), "refNf");
        if (dto.peso() == null || dto.peso().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("peso deve ser maior que zero");
        }
        if (dto.ipi() == null || dto.ipi().compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("ipi não pode ser negativo");
        }
        if (dto.qtdPorEmbalagem() == null || dto.qtdPorEmbalagem() <= 0) {
            throw new ValidationException("qtdPorEmbalagem deve ser maior que zero");
        }
        if (dto.litragemId() == null) {
            throw new ValidationException("litragemId é obrigatório");
        }
        if (dto.categoriaId() == null) {
            throw new ValidationException("categoriaId é obrigatório");
        }
        assertNotBlank(dto.ncmId(), "ncmId");
        assertValidUUID(dto.ncmId(), "ncmId");
    }

    /**
     * Executa a responsabilidade de buscarNcm.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private NcmModel buscarNcm(String ncmId) {
        UUID uuid = UUID.fromString(ncmId.trim());
        return ncmRepository.findById(uuid)
                .orElseThrow(() -> new BusinessException("NCM não encontrado para o id: " + uuid));
    }

    /**
     * Executa a responsabilidade de buscarCategoria.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private ProdutoCategoriaModel buscarCategoria(Long categoriaId) {
        return categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new BusinessException("Categoria não encontrada para o id: " + categoriaId));
    }

    /**
     * Executa a responsabilidade de buscarLitragem.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private ProdutoLitragemModel buscarLitragem(Long litragemId) {
        return litragemRepository.findById(litragemId)
                .orElseThrow(() -> new BusinessException("Litragem não encontrada para o id: " + litragemId));
    }

    /**
     * Executa a responsabilidade de aplicarDados.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private void aplicarDados(
            ProdutoModel destino,
            ProdutoDTO dto,
            NcmModel ncm,
            ProdutoCategoriaModel categoria,
            ProdutoLitragemModel litragem) {
        destino.setNome(dto.nome().trim());
        destino.setRefNf(dto.refNf().trim());
        destino.setPeso(dto.peso());
        destino.setIpi(dto.ipi());
        destino.setQtdPorEmbalagem(dto.qtdPorEmbalagem());
        destino.setNcm(ncm);
        destino.setCategoria(categoria);
        destino.setLitragem(litragem);
    }
}