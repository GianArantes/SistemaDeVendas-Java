/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.sistema_de_vendas.services.ClienteService;
import br.com.sistema_de_vendas.services.NcmEstadoService;
import br.com.sistema_de_vendas.services.NcmService;
import br.com.sistema_de_vendas.services.PastaService;
import br.com.sistema_de_vendas.services.PrazoService;
import br.com.sistema_de_vendas.services.ProdutoCategoriaService;
import br.com.sistema_de_vendas.services.ProdutoLitragemService;
import br.com.sistema_de_vendas.services.ProdutoService;
import br.com.sistema_de_vendas.services.ProdutoTabelaPrecoService;
import br.com.sistema_de_vendas.services.TabelaPrecoService;
import br.com.sistema_de_vendas.services.TransportadoraService;
import br.com.sistema_de_vendas.services.UsuarioService;

@ExtendWith(MockitoExtension.class)
class ControllersListingTest {

    @Mock private ClienteService clienteService;
    @Mock private NcmEstadoService ncmEstadoService;
    @Mock private NcmService ncmService;
    @Mock private PastaService pastaService;
    @Mock private PrazoService prazoService;
    @Mock private ProdutoCategoriaService produtoCategoriaService;
    @Mock private ProdutoLitragemService produtoLitragemService;
    @Mock private ProdutoService produtoService;
    @Mock private ProdutoTabelaPrecoService produtoTabelaPrecoService;
    @Mock private TabelaPrecoService tabelaPrecoService;
    @Mock private TransportadoraService transportadoraService;
    @Mock private UsuarioService usuarioService;

    @InjectMocks private ClienteController clienteController;
    @InjectMocks private NcmEstadoController ncmEstadoController;
    @InjectMocks private NcmController ncmController;
    @InjectMocks private PastaController pastaController;
    @InjectMocks private PrazoController prazoController;
    @InjectMocks private ProdutoCategoriaController produtoCategoriaController;
    @InjectMocks private ProdutoLitragemController produtoLitragemController;
    @InjectMocks private ProdutoController produtoController;
    @InjectMocks private ProdutoTabelaPrecoController produtoTabelaPrecoController;
    @InjectMocks private TabelaPrecoController tabelaPrecoController;
    @InjectMocks private TransportadoraController transportadoraController;
    @InjectMocks private UsuarioController usuarioController;

    @Test
    void deveResponderNasListagensPrincipais() {
        UUID id = UUID.randomUUID();
        assertNotNull(clienteController.listar());
        assertNotNull(ncmEstadoController.listarNcmsEstados(id));
        assertNotNull(ncmController.listarNcms());
        assertNotNull(pastaController.listarPorUsuario(id));
        assertNotNull(prazoController.buscarTodos());
        assertNotNull(produtoCategoriaController.listarProdutoCategoria());
        assertNotNull(produtoLitragemController.listar());
        assertNotNull(produtoController.listarProdutos());
        assertNotNull(produtoTabelaPrecoController.listar(1L));
        assertNotNull(tabelaPrecoController.listar());
        assertNotNull(transportadoraController.listar());
        assertNotNull(usuarioController.listarUsuarios());
    }
}
