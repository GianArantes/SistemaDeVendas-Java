package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.sistema_de_vendas.models.ProdutoModel;

public record ProdutoResponseDTO(
        Long id,
        String refNf,
        String nome,
        BigDecimal ipi,
        BigDecimal peso,
        Long categoriaId,
        Long litragemId,
        Integer qtdPorEmbalagem,
        UUID ncmId) {
    public static ProdutoResponseDTO fromModel(ProdutoModel produto) {
        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getRefNf(),
                produto.getNome(),
                produto.getIpi(),
                produto.getPeso(),
                produto.getCategoria().getId(),
                produto.getLitragem().getId(),
                produto.getQtdPorEmbalagem(),
                produto.getNcm().getId());

    }
}
