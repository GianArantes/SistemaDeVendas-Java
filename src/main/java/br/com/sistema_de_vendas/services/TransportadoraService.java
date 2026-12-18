package br.com.sistema_de_vendas.services;

import java.util.List;
import org.springframework.stereotype.Service;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.dtos.CnpjResponseDTO;
import br.com.sistema_de_vendas.dtos.EnderecoResponseDTO;
import br.com.sistema_de_vendas.dtos.TransportadoraDTO;
import br.com.sistema_de_vendas.dtos.TransportadoraResponseDTO;
import br.com.sistema_de_vendas.models.EnderecoModel;
import br.com.sistema_de_vendas.models.TransportadoraModel;
import br.com.sistema_de_vendas.repositories.TransportadoraRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
/**
 * Classe TransportadoraService do pacote br.com.sistema_de_vendas.services.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class TransportadoraService {

    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final TransportadoraRepository transportadoraRepository;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private final ConsultaCnpjService consultaCnpjService;

    /**
     * Executa a responsabilidade de cadastrar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public TransportadoraResponseDTO cadastrar(TransportadoraDTO dto) {
        CnpjResponseDTO consulta = consultaCnpjService.consultar(dto.cnpj());
        if (consulta == null) {
            throw new BusinessException("CNPJ não encontrado");
        }

        TransportadoraModel transportadora = new TransportadoraModel();
        transportadora.setCnpj(consulta.cnpj());
        transportadora.setRazaoSocial(consulta.razaoSocial());
        transportadora.setNomeFantasia(consulta.nomeFantasia());
        transportadora.setTelefone(dto.telefone());
        EnderecoModel endereco = new EnderecoModel();
        endereco.setCep(consulta.cep());
        endereco.setLogradouro(consulta.logradouro());
        endereco.setNumero(consulta.numero());
        endereco.setComplemento(consulta.complemento());
        endereco.setBairro(consulta.bairro());
        endereco.setCidade(consulta.cidade());
        endereco.setEstado(consulta.uf());
        transportadora.setEnderecoRegistro(endereco);

        return TransportadoraResponseDTO.fromModel(transportadoraRepository.save(transportadora));
    }

    /**
     * Executa a responsabilidade de atualizar.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public TransportadoraResponseDTO atualizar(Long id, TransportadoraDTO dto) {
        TransportadoraModel transportadora = transportadoraRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada"));
        transportadora.setTelefone(dto.telefone());

        return TransportadoraResponseDTO.fromModel(transportadoraRepository.save(transportadora));
    }

    /**
     * Executa a responsabilidade de findByCnpj.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public TransportadoraResponseDTO findByCnpj(String cnpj) {
        return TransportadoraResponseDTO.fromModel(transportadoraRepository.findByCnpj(cnpj).orElse(null));
    }

    /**
     * Executa a responsabilidade de findAll.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public List<TransportadoraResponseDTO> findAll() {
        return transportadoraRepository.findAll().stream().map(TransportadoraResponseDTO::fromModel).toList();
    }

    /**
     * Executa a responsabilidade de findById.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public TransportadoraResponseDTO findById(Long id) {
        return TransportadoraResponseDTO.fromModel(transportadoraRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada")));
    }

    /**
     * Executa a responsabilidade de deleteById.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void deleteById(Long id) {
        TransportadoraModel transportadora = transportadoraRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada"));
        transportadoraRepository.delete(transportadora);
    }

    /**
     * Executa a responsabilidade de fromModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public static TransportadoraResponseDTO fromModel(TransportadoraModel model) {
        return new TransportadoraResponseDTO(
                model.getId(),
                model.getRazaoSocial(),
                model.getNomeFantasia(),
                model.getCnpj(),
                EnderecoResponseDTO.fromModel(model.getEnderecoRegistro()),
                model.getTelefone());
    }

    /**
     * Executa a responsabilidade de toModel.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public TransportadoraModel toModel (TransportadoraResponseDTO dto){
        TransportadoraModel transportadora = transportadoraRepository.findById(dto.id())
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada"));
        return transportadora;
    }

}

