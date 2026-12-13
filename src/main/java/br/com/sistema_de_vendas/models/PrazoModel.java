package br.com.sistema_de_vendas.models;

import java.math.BigDecimal;

import br.com.sistema_de_vendas.models.Enum.TipoPrazo;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
public class PrazoModel {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private String prazo;
    private TipoPrazo tipoPrazo;
    private BigDecimal desconto;
    
}
