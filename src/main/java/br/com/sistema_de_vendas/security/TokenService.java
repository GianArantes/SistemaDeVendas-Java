package br.com.sistema_de_vendas.security;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;

import br.com.sistema_de_vendas.models.UsuarioModel;

@Component
public class TokenService {

    private static final Duration TEMPO_EXPIRACAO = Duration.ofMinutes(15);
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final Base64.Encoder BASE64_URL_ENCODER = Base64.getUrlEncoder().withoutPadding();

    @Value("${api.security.token.secret}")
    private String SECRET;

    private static final String ISSUER = "Sistema de Vendas API";

    public String gerarToken(UsuarioModel usuario) {

        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET);
            String token = JWT.create()
                    .withIssuer(ISSUER)
                    .withSubject(usuario.getEmail())
                    .withClaim("role", usuario.getRole().name())
                    .withExpiresAt(gerarDataDeExpiracao())
                    .sign(algorithm);

            return token;
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar token ", exception);
        }

    }

    public Instant gerarDataDeExpiracao() {
        return LocalDateTime.now().plusHours(2).toInstant(java.time.ZoneOffset.of("-03:00"));
    }

    public String validaToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(SECRET);
            return JWT.require(algorithm)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token)
                    .getSubject();

        } catch (JWTVerificationException exception) {
            return "";
        }
    }

    public String extrairRole(String token) {
        try {
            Algorithm algoritmo = Algorithm.HMAC256(SECRET);
            return JWT.require(algoritmo)
                    .withIssuer(ISSUER)
                    .build()
                    .verify(token)
                    .getClaim("role")
                    .asString();
        } catch (JWTVerificationException exception) {
            return null;
        }
    }

    public TokenDTO gerarTokenAtivacaoUsuarioOuSenha() {
        byte[] randomBytes = new byte[32]; // 256 bits de entropia
        SECURE_RANDOM.nextBytes(randomBytes);

        String token = BASE64_URL_ENCODER.encodeToString(randomBytes);
        Instant expiraEm = Instant.now().plus(TEMPO_EXPIRACAO);

        return new TokenDTO(token, expiraEm);
    }
}