/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import br.com.sistema_de_vendas.services.PedidoPdfService;
import br.com.sistema_de_vendas.services.PedidoService;

@ExtendWith(MockitoExtension.class)
class PedidoControllerTest {

    @Mock private PedidoService pedidoService;
    @Mock private PedidoPdfService pedidoPdfService;
    @InjectMocks private PedidoController pedidoController;

    @Test
    void deveRetornarNoContentAoExcluirPedido() {
        when(pedidoService.deletar(10L)).thenReturn(true);

        assertEquals(HttpStatus.NO_CONTENT, pedidoController.deletar(10L).getStatusCode());
    }

    @Test
    void deveRetornarNotFoundQuandoPedidoNaoExiste() {
        when(pedidoService.deletar(10L)).thenReturn(false);

        assertEquals(HttpStatus.NOT_FOUND, pedidoController.deletar(10L).getStatusCode());
    }

    @Test
    void deveGerarRespostaPdf() {
        when(pedidoPdfService.gerarPdfPorId(10L)).thenReturn(new byte[] { 1, 2 });

        assertEquals(HttpStatus.OK, pedidoController.gerarPdf(10L).getStatusCode());
    }
}
