package br.com.sistema_de_vendas.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.sistema_de_vendas.models.TransportadoraModel;

@Repository 
/**
 * Classe TransportadoraRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface TransportadoraRepository extends JpaRepository<TransportadoraModel, Long>{
    Optional<TransportadoraModel> findByCnpj(String cnpj);
    boolean existsByCnpj(String cnpj);

}

