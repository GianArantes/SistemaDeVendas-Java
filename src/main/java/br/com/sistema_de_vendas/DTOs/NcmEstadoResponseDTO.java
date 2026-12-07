package br.com.sistema_de_vendas.DTOs;

import java.math.BigDecimal;
import java.util.UUID;

import br.com.sistema_de_vendas.models.NcmEstadoModel;

public record NcmEstadoResponseDTO(
        UUID id,
        String estado,
        BigDecimal aliquota

) {

    public static NcmEstadoResponseDTO fromModel(NcmEstadoModel ncmEstado) {
        return new NcmEstadoResponseDTO(
                ncmEstado.getId(),
                ncmEstado.getEstado(),
                ncmEstado.getAliquota());
    }
}
