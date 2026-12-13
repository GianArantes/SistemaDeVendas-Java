package br.com.sistema_de_vendas.security;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;

import org.springframework.stereotype.Component;

@Component
public class GeradorTokenService {

    private static final Duration TEMPO_EXPIRACAO = Duration.ofMinutes(15);
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final Base64.Encoder BASE64_URL_ENCODER = Base64.getUrlEncoder().withoutPadding();

    public TokenDTO gerarToken() {
        byte[] randomBytes = new byte[32]; // 256 bits de entropia
        SECURE_RANDOM.nextBytes(randomBytes);

        String token = BASE64_URL_ENCODER.encodeToString(randomBytes);
        Instant expiraEm = Instant.now().plus(TEMPO_EXPIRACAO);

        return new TokenDTO(token, expiraEm);
    }
}