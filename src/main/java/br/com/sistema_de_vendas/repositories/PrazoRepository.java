package br.com.sistema_de_vendas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.sistema_de_vendas.models.PrazoModel;

@Repository 
/**
 * Classe PrazoRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface PrazoRepository extends JpaRepository<PrazoModel, Long> {
    

}

