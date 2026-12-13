package br.com.sistema_de_vendas.dtos;

import java.time.LocalDate;
import java.util.UUID;

import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.Enum.ClienteStatus;

public record ClienteResponseDTO(
        UUID id,
        LocalDate dataFundacao,
        String razaoSocial,
        String nomeFantasia,
        String cnpj,
        String ie,
        EnderecoResponseDTO enderecoRegistro,
        EnderecoResponseDTO enderecoEntrega,
        EnderecoResponseDTO enderecoFaturamento,
        ClienteStatus status,
        String situacaoCadastral
) {
    public static ClienteResponseDTO fromModel(ClienteModel model) {
        return new ClienteResponseDTO(
                model.getId(),
                model.getDataFundacao(),
                model.getNomeOficial(),
                model.getNomeFantasia(),
                model.getDocumento(),
                model.getIe(),
                EnderecoResponseDTO.fromModel(model.getEnderecoRegistro()),
                EnderecoResponseDTO.fromModel(model.getEnderecoEntrega()),
                EnderecoResponseDTO.fromModel(model.getEnderecoCobranca()),
                model.getStatus(),
                model.getSituacaoCadastral()
        );
    }

}
