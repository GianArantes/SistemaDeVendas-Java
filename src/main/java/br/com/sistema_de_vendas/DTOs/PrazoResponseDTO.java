package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.Enum.TipoPrazo;

/**
 * Classe PrazoResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record PrazoResponseDTO(
        Long id,
        String prazo,
        BigDecimal desconto,
        String tipoPrazo,
        Long pastaId

) {
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static PrazoResponseDTO fromModel(PrazoModel prazo) {
        return new PrazoResponseDTO(
                prazo.getId(),
                prazo.getPrazo(),
                prazo.getDesconto(),
                prazo.getTipoPrazo().name(),
                prazo.getPasta().getId());
    }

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
                .id(this.id)
                .prazo(this.prazo)
                .tipoPrazo(TipoPrazo.fromString(this.tipoPrazo))
                .desconto(this.desconto)
                .build();

    }

}

