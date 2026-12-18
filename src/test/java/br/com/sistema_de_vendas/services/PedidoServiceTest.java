/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.PedidoRepository;
import br.com.sistema_de_vendas.repositories.PrazoRepository;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock private TabelaPrecoService tabelaPrecoService;
    @Mock private UsuarioService usuarioService;
    @Mock private PedidoItemService pedidoItemService;
    @Mock private PedidoRepository pedidoRepository;
    @Mock private ClienteService clienteService;
    @Mock private TransportadoraService transportadoraService;
    @Mock private PastaRepository pastaRepository;
    @Mock private PrazoRepository prazoRepository;
    @InjectMocks private PedidoService pedidoService;

    @Test
    void deveRetornarFalsoQuandoPedidoNaoExiste() {
        when(pedidoRepository.existsById(10L)).thenReturn(false);

        assertFalse(pedidoService.deletar(10L));
    }

    @Test
    void deveExcluirPedidoExistente() {
        when(pedidoRepository.existsById(10L)).thenReturn(true);

        assertTrue(pedidoService.deletar(10L));
        verify(pedidoRepository).deleteById(10L);
    }
}
