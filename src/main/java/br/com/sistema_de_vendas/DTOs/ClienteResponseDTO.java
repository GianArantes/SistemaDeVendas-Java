package br.com.sistema_de_vendas.dtos;

import java.time.LocalDate;
import java.util.UUID;

import br.com.sistema_de_vendas.models.ClienteModel;
import br.com.sistema_de_vendas.models.Enum.ClienteStatus;

/**
 * Classe ClienteResponseDTO do pacote br.com.sistema_de_vendas.dtos.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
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
    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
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

