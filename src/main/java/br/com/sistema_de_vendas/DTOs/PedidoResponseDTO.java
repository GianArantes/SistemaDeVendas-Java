package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import br.com.sistema_de_vendas.models.PedidoModel;

/**
 * Classe PedidoResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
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
        /**
         * Executa a responsabilidade de fromModel.
         *
         * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
         * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
         * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
         * antes de considerar o cenário concluído.
         */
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