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
/**
 * Classe PedidoModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PedidoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "cliente_id", nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private ClienteModel cliente;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private PedidoStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pasta_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private PastaModel pasta;

    @Column(name = "estado", length = 2, nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String estado;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UsuarioModel vendedor;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal valorTotalProdutos;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal impostos;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal valorTotal;
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private BigDecimal desconto;
    @Column(name = "frete", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Frete frete;
    @Column(name = "data_emissao", length = 2, nullable = true)
    /**
     * Executa a responsabilidade de now.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    private LocalDate dataEmissao = LocalDate.now();

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "prazo_id", nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private PrazoModel prazo;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "transportadora_id", nullable = true)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private TransportadoraModel transportadora;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoItemModel> itens = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tabela_preco_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private TabelaPrecoModel tabelaPreco;

    @Column(length = 2000)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String observacao;

    /**
     * Executa a responsabilidade de adicionarItem.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void adicionarItem(PedidoItemModel item) {
        this.itens.add(item);
        item.setPedido(this);
    }

}