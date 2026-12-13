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
public class TransportadoraService {

    private final TransportadoraRepository transportadoraRepository;
    private final ConsultaCnpjService consultaCnpjService;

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

    public TransportadoraResponseDTO atualizar(Long id, TransportadoraDTO dto) {
        TransportadoraModel transportadora = transportadoraRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada"));
        transportadora.setTelefone(dto.telefone());

        return TransportadoraResponseDTO.fromModel(transportadoraRepository.save(transportadora));
    }

    public TransportadoraResponseDTO findByCnpj(String cnpj) {
        return TransportadoraResponseDTO.fromModel(transportadoraRepository.findByCnpj(cnpj).orElse(null));
    }

    public List<TransportadoraResponseDTO> findAll() {
        return transportadoraRepository.findAll().stream().map(TransportadoraResponseDTO::fromModel).toList();
    }

    public TransportadoraResponseDTO findById(Long id) {
        return TransportadoraResponseDTO.fromModel(transportadoraRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada")));
    }

    public void deleteById(Long id) {
        TransportadoraModel transportadora = transportadoraRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada"));
        transportadoraRepository.delete(transportadora);
    }

    public static TransportadoraResponseDTO fromModel(TransportadoraModel model) {
        return new TransportadoraResponseDTO(
                model.getId(),
                model.getRazaoSocial(),
                model.getNomeFantasia(),
                model.getCnpj(),
                EnderecoResponseDTO.fromModel(model.getEnderecoRegistro()),
                model.getTelefone());
    }

    public TransportadoraModel toModel (TransportadoraResponseDTO dto){
        TransportadoraModel transportadora = transportadoraRepository.findById(dto.id())
                .orElseThrow(() -> new BusinessException("Transportadora não encontrada"));
        return transportadora;
    }

}
