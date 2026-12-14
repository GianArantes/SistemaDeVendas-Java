package br.com.sistema_de_vendas.models;

import java.util.ArrayList;
import java.util.List;
import br.com.sistema_de_vendas.models.Enum.Frete;
import br.com.sistema_de_vendas.models.Enum.PedidoStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "cliente_id", nullable = true)
    private ClienteModel cliente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PedidoStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pasta_id", nullable = false)
    private PastaModel pasta;

    @Column(name = "estado", length = 2, nullable = false)
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private UsuarioModel vendedor;
    private BigDecimal valorTotalProdutos;
    private BigDecimal impostos;
    private BigDecimal valorTotal;
    private BigDecimal desconto;
    @Column(name = "frete", nullable = false)
    private Frete frete;
    @Column(name = "data_emissao", length = 2, nullable = true)
    private LocalDate dataEmissao = LocalDate.now();

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "prazo_id", nullable = true)
    private PrazoModel prazo;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "transportadora_id", nullable = true)
    private TransportadoraModel transportadora;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoItemModel> itens = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tabela_preco_id", nullable = false)
    private TabelaPrecoModel tabelaPreco;

    @Column(length = 2000)
    private String observacao;

    public void adicionarItem(PedidoItemModel item) {
        this.itens.add(item);
        item.setPedido(this);
    }

}