/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.sistema_de_vendas.Exception.BusinessException;
import br.com.sistema_de_vendas.repositories.PastaRepository;
import br.com.sistema_de_vendas.repositories.PrazoRepository;

@ExtendWith(MockitoExtension.class)
class PrazoServiceTest {

    @Mock
    private PastaRepository pastaRepository;

    @Mock
    private PrazoRepository prazoRepository;

    @InjectMocks
    private PrazoService prazoService;

    @Test
    void deveListarPrazos() {
        when(prazoRepository.findAll()).thenReturn(List.of());

        assertEquals(List.of(), prazoService.buscarTodos());
    }

    @Test
    void deveLancarExcecaoQuandoPrazoNaoExiste() {
        when(prazoRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () -> prazoService.buscarPorId(10L));
    }
}
