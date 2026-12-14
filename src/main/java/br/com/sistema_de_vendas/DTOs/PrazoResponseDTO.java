package br.com.sistema_de_vendas.dtos;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.Enum.TipoPrazo;

public record PrazoResponseDTO(
        Long id,
        String prazo,
        BigDecimal desconto,
        String tipoPrazo,
        Long pastaId

) {
    public static PrazoResponseDTO fromModel(PrazoModel prazo) {
        return new PrazoResponseDTO(
                prazo.getId(),
                prazo.getPrazo(),
                prazo.getDesconto(),
                prazo.getTipoPrazo().name(),
                prazo.getPasta().getId());
    }

    public PrazoModel toModel() {
        return PrazoModel.builder()
                .id(this.id)
                .prazo(this.prazo)
                .tipoPrazo(TipoPrazo.fromString(this.tipoPrazo))
                .desconto(this.desconto)
                .build();

    }

}
