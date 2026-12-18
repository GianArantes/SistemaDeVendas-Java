package br.com.sistema_de_vendas.services;

import static br.com.sistema_de_vendas.services.ValidationUtils.assertNonNegative;
import static br.com.sistema_de_vendas.services.ValidationUtils.assertNotBlank;
import java.util.List;
import org.springframework.stereotype.Service;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.PrazoInputDTO;
import br.com.sistema_de_vendas.dtos.PrazoResponseDTO;
import br.com.sistema_de_vendas.models.PastaModel;
import br.com.sistema_de_vendas.models.PrazoModel;
import br.com.sistema_de_vendas.models.Enum.TipoPrazo;
import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.PrazoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
/**
 * Classe PrazoService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PrazoService {
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PastaRepository pastaRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final PrazoRepository prazoRepository;

    /**
     * Executa a responsabilidade de salvar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public PrazoResponseDTO salvar(PrazoInputDTO dto) {
        validate(dto);
        PrazoModel prazo = new PrazoModel();
        PastaModel pasta = pastaRepository.findById(dto.pastaId())
                .orElseThrow(() -> new BusinessException("Pasta não encontrada"));
        prazo.setPrazo(dto.prazo());
        prazo.setTipoPrazo(TipoPrazo.fromString(dto.tipoPrazo()));
        prazo.setDesconto(dto.desconto());
        prazo.setPasta(pasta);
        return PrazoResponseDTO.fromModel(prazoRepository.save(prazo));
    }

    /**
     * Executa a responsabilidade de buscarPorId.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public PrazoResponseDTO buscarPorId(Long id) {
        return PrazoResponseDTO.fromModel(
                prazoRepository.findById(id).orElseThrow(() -> new BusinessException("Prazo não encontrado")));
    }

    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public PrazoResponseDTO atualizar(Long id, PrazoInputDTO dto) {
        validate(dto);
        PrazoModel prazo = prazoRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Prazo não encontrado"));
        PastaModel pasta = pastaRepository.findById(dto.pastaId())
                .orElseThrow(() -> new BusinessException("Pasta não encontrada"));
        prazo.setPrazo(dto.prazo());
        prazo.setTipoPrazo(TipoPrazo.fromString(dto.tipoPrazo()));
        prazo.setDesconto(dto.desconto());
        prazo.setPasta(pasta);
        prazoRepository.save(prazo);
        return PrazoResponseDTO.fromModel(prazo);
    }

    /**
     * Executa a responsabilidade de buscarTodos.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<PrazoResponseDTO> buscarTodos() {
        return prazoRepository.findAll().stream().map(PrazoResponseDTO::fromModel).toList();
    }

    /**
     * Executa a responsabilidade de validate.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void validate(PrazoInputDTO dto) {
        assertNotBlank(dto.prazo(), "prazo");
        assertNotBlank(dto.tipoPrazo(), "tipoPrazo");
        assertNonNegative(dto.desconto(), "desconto");
    }

}

