package br.com.sistema_de_vendas.dtos;

import java.util.UUID;
import br.com.sistema_de_vendas.models.NcmModel;

public record NcmResponseDTO(
        UUID id,
        String codigo,
        String descricao
) {

public static NcmResponseDTO fromModel(NcmModel ncm) {
    return new NcmResponseDTO(
            ncm.getId(),
            ncm.getCodigo(),
            ncm.getDescricao()
    );
}

}