package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.Enum.TipoPrazo;

/**
 * Classe PrazoInputDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record PrazoInputDTO(
                String prazo,
                String tipoPrazo,
                BigDecimal desconto,
                Long pastaId

) {
        /**
         * Executa a responsabilidade de toModel.
         *
         * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
         * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
         * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
         * antes de considerar o cenário concluído.
         */
        public PrazoModel toModel() {
                return PrazoModel.builder()
                                .prazo(this.prazo)
                                .tipoPrazo(TipoPrazo.valueOf(this.tipoPrazo.trim().toUpperCase()))
                                .desconto(this.desconto)
                                .build();

        }

}

