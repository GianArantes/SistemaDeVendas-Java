package br.com.sistema_de_vendas.repositories;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import br.com.sistema_de_vendas.models.PedidoModel;
import br.com.sistema_de_vendas.models.Enum.PedidoStatus;

@Repository
/**
 * Classe PedidoRepository do pacote br.com.sistema_de_vendas.repositories.
 * Responsável pelas responsabilidades de interface relacionadas ao fluxo da aplicação.
 */
public interface PedidoRepository extends JpaRepository<PedidoModel, Long> {

    List<PedidoModel> findAllByClienteIdAndVendedorId(UUID clienteId, UUID vendedorId);

    List<PedidoModel> findAllByClienteId(UUID clienteId);

    List<PedidoModel> findAllByVendedorId(UUID vendedorId);

    void deleteAllByVendedorId(UUID vendedorId);

    List<PedidoModel> findAllByStatus(PedidoStatus status);

    List<PedidoModel> findAllByPasta_Id(Long pastaId);

}

