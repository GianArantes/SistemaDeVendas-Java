package br.com.sistema_de_vendas.security;

import java.time.Instant;

public record TokenDTO(
        String token,
        Instant expiraEm
) {
    public boolean estaExpirado() {
        return Instant.now().isAfter(expiraEm);
    }
}