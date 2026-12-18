package br.com.sistema_de_vendas.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "transportadora")
/**
 * Classe TransportadoraModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class TransportadoraModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Long id;

    @Column(nullable = false, length = 200)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String razaoSocial;

    @Column(nullable = true, length = 200)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String nomeFantasia;

    @Column(nullable = false, unique = true, length = 14)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String cnpj;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "endereco_registro_id")
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private EnderecoModel enderecoRegistro;

    @Column(nullable = true, length = 30)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String telefone;
}

