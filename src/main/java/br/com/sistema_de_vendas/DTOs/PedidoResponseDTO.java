package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import br.com.sistema_de_vendas.models.PedidoModel;

public record PedidoResponseDTO(

    Long id,
    String estado,
    ClienteResponseDTO cliente,
    UUID vendedor,
    BigDecimal desconto,
    BigDecimal valorTotalProdutos,
    BigDecimal impostos,
    BigDecimal valorTotal,
    String tabelaPreco,
    List<PedidoItemResponseDTO> itens
    
) {
        public static PedidoResponseDTO fromModel(PedidoModel pedido) {
        UUID vendedorId = pedido.getVendedor() != null ? pedido.getVendedor().getId() : null;
        String nomeTabela = pedido.getTabelaPreco() != null ? pedido.getTabelaPreco().getNomeTabela() : null;
        List<PedidoItemResponseDTO> itensDto = pedido.getItens() == null
                ? List.of()
                : pedido.getItens().stream()
                        .map(PedidoItemResponseDTO::fromModel)
                        .toList();

        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getEstado(),
                ClienteResponseDTO.fromModel(pedido.getCliente()),
                vendedorId,
                pedido.getDesconto(),
                pedido.getValorTotalProdutos(),
                pedido.getImpostos(),
                pedido.getValorTotal(),
                nomeTabela,
                itensDto);
    }
    
}