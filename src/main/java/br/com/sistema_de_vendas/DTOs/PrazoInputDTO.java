package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.Enum.TipoPrazo;

public record PrazoInputDTO(
                String prazo,
                String tipoPrazo,
                BigDecimal desconto,
                Long pastaId

) {
        public PrazoModel toModel() {
                return PrazoModel.builder()
                                .prazo(this.prazo)
                                .tipoPrazo(TipoPrazo.valueOf(this.tipoPrazo.trim().toUpperCase()))
                                .desconto(this.desconto)
                                .build();

        }

}
