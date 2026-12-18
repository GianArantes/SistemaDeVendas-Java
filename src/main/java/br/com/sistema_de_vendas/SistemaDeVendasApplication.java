/*
 * Copyright (C) 2026 Gianpaolo Elias Arantes (GianArantes)
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License.
 */

package br.com.sistema_de_vendas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicação principal do sistema de vendas.
 *
 * Inicializa o contexto Spring Boot e dispara o servidor embutido.
 */
@SpringBootApplication
/**
 * Classe SistemaDeVendasApplication do pacote br.com.sistema_de_vendas.
 * Responsável pelas responsabilidades de class relacionadas ao fluxo da aplicação.
 */
public class SistemaDeVendasApplication {

	/**
	 * Executa a responsabilidade de main.
	 *
	 * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
	 * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
	 * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
	 * antes de considerar o cenário concluído.
	 */
	public static void main(String[] args) {
		SpringApplication.run(SistemaDeVendasApplication.class, args);
	}

}

