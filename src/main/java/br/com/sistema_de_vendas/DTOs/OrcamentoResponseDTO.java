package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import br.com.sistema_de_vendas.models.OrcamentoModel;

public record OrcamentoResponseDTO(

    Long id,
    String estado,
    UUID vendedor,
    BigDecimal desconto,
    BigDecimal valorTotalProdutos,
    BigDecimal impostos,
    BigDecimal valorTotal,
    String tabelaPreco,
    List<OrcamentoItemResponseDTO> itens
    
) {
    public static OrcamentoResponseDTO fromModel(OrcamentoModel orcamento) {
        UUID vendedorId = orcamento.getVendedor() != null ? orcamento.getVendedor().getId() : null;
        String nomeTabela = orcamento.getTabelaPreco() != null ? orcamento.getTabelaPreco().getNomeTabela() : null;
        List<OrcamentoItemResponseDTO> itensDto = orcamento.getItens() == null
                ? List.of()
                : orcamento.getItens().stream()
                        .map(OrcamentoItemResponseDTO::fromModel)
                        .toList();

        return new OrcamentoResponseDTO(
                orcamento.getId(),
                orcamento.getEstado(),
                vendedorId,
                orcamento.getDesconto(),
                orcamento.getValorTotalProdutos(),
                orcamento.getImpostos(),
                orcamento.getValorTotal(),
                nomeTabela,
                itensDto
        );
    }
}