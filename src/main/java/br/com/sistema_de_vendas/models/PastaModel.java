/*
- Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
- This program is free software: you can redistribute it and/or modify
- it under the terms of the GNU General Public License as published by
- the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Entity
@Table(name = "pastas")
/**
 * Classe PastaModel do pacote br.com.sistema_de_vendas.models.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class PastaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private Long id;

    @Column(nullable = false, length = 120)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String nome;

    @Column(length = 500)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private String descricao;

    @Column(nullable = false)
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private boolean ativa = true;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "criador_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    /** Campo ou dependência usado pela classe; seu estado integra o comportamento do objeto. */
    private UsuarioModel criador;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "usuario_pasta",
            joinColumns = @JoinColumn(name = "pasta_id"),
            inverseJoinColumns = @JoinColumn(name = "usuario_id")
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<UsuarioModel> usuarios = new HashSet<>();

    /**
     * Executa a responsabilidade de adicionarUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void adicionarUsuario(UsuarioModel usuario) {
        if (usuario != null) {
            this.usuarios.add(usuario);
        }
    }

    /**
     * Executa a responsabilidade de removerUsuario.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public void removerUsuario(UsuarioModel usuario) {
        if (usuario != null) {
            this.usuarios.remove(usuario);
        }
    }
}