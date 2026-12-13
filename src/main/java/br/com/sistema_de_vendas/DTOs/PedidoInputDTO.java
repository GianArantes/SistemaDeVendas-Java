package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.Enum.Frete;

public record PedidoInputDTO(

                ClienteModel cliente,
                String estado,
                UUID vendedorId,
                Long tabelaPreco,
                BigDecimal desconto,
                List<PedidoItemInputDTO> itens,
                Frete frete,
                Long transportadoraId) {

}
