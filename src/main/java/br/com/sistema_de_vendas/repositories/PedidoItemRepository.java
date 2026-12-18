package br.com.sistema_de_vendas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.sistema_de_vendas.models.PedidoItemModel;

@Repository 
/**
 * Classe PedidoItemRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface PedidoItemRepository extends JpaRepository<PedidoItemModel, Long> {

}

