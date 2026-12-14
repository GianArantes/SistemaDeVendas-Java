/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.models;

import java.time.LocalDate;
import java.util.UUID;

import br.com.sistema_de_vendas.dtos.CnpjResponseDTO;
import br.com.sistema_de_vendas.models.Enum.ClienteStatus;
import br.com.sistema_de_vendas.models.Enum.TipoPessoa;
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
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "clientes", uniqueConstraints = @UniqueConstraint(columnNames = { "pasta_id", "cpf_cnpj" }))
@AllArgsConstructor
@NoArgsConstructor
public class ClienteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pasta_id", nullable = false)
    private PastaModel pasta;

    @Column(nullable = true)
    private LocalDate dataFundacao;

    @Column(nullable = true, length = 200)
    private String nomeOficial;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPessoa tipoPessoa;

    @Column(nullable = true, length = 200)
    private String nomeFantasia;

    @Column(nullable = false, length = 14)
    private String documento;

    @Column(nullable = true, length = 30)
    private String ie;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "endereco_registro_id", nullable = true)
    private EnderecoModel enderecoRegistro;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "endereco_entrega_id", nullable = true)
    private EnderecoModel enderecoEntrega;

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinColumn(name = "endereco_cobranca_id", nullable = true)
    private EnderecoModel enderecoCobranca;

    @Column(nullable = true, unique = false, length = 100)
    private String email;

    @Column(nullable = true, length = 30)
    private String telefone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClienteStatus status;

    @Column(nullable = true, length = 30)
    private String situacaoCadastral;

    public static ClienteModel toModel(CnpjResponseDTO dto) {
        ClienteModel cliente = new ClienteModel();
        cliente.setDocumento(dto.cnpj());
        cliente.setStatus(ClienteStatus.ATIVO);
        cliente.setSituacaoCadastral(dto.situacaoCadastral());
        cliente.setDataFundacao(LocalDate.parse(dto.dataAbertura()));
        cliente.setNomeOficial(dto.razaoSocial());
        cliente.setNomeFantasia(dto.nomeFantasia());
        cliente.setIe("");
        EnderecoModel endereco = new EnderecoModel();
        endereco.setLogradouro(dto.logradouro());
        endereco.setNumero(dto.numero());
        endereco.setComplemento(dto.complemento());
        endereco.setBairro(dto.bairro());
        endereco.setCidade(dto.cidade());
        endereco.setEstado(dto.uf());
        endereco.setCep(dto.cep());
        cliente.enderecoRegistro = endereco;
        cliente.enderecoCobranca = endereco;
        cliente.enderecoEntrega = endereco;
        return cliente;
    }

}
