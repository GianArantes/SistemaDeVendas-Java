package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.Enum.Frete;

/**
 * Classe PedidoInputDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record PedidoInputDTO(

                Long pastaId,
                ClienteModel cliente,
                String estado,
                UUID vendedorId,
                Long tabelaPrecoId,
                BigDecimal desconto,
                List<PedidoItemInputDTO> itens,
                Long prazoId,
                Frete frete,
                Long transportadoraId) {

}

