package br.com.sistema_de_vendas.models;

import java.time.Instant;
import java.util.UUID;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tokens_acesso")
@Data
@AllArgsConstructor
@NoArgsConstructor
/**
 * Classe TokenModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class TokenModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UUID id;

    @Column(nullable = false, unique = true, length = 128)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String token;

    @Column(name = "expira_em", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Instant expiraEm;

    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private boolean usado = false;

    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UsuarioModel usuario;
}