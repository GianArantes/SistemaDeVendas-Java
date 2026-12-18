package br.com.sistema_de_vendas.security;

import java.time.Instant;

/**
 * Classe TokenDTO do pacote br.com.sistema_de_vendas.security.
 * Responsável pelas responsabilidades de record relacionadas ao fluxo da aplicação.
 */
public record TokenDTO(
        String token,
        Instant expiraEm
) {
    /**
     * Executa a responsabilidade de estaExpirado.
     *
     * Fluxo esperado: valida ou prepara as entradas necessárias, consulta ou transforma
     * as dependências envolvidas e retorna o resultado ou aplica a alteração solicitada.
     * Deve-se verificar regras de autorização, dados ausentes e falhas das dependências
     * antes de considerar o cenário concluído.
     */
    public boolean estaExpirado() {
        return Instant.now().isAfter(expiraEm);
    }
}