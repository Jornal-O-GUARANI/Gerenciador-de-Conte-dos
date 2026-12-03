package br.com.amapadigital.gerenciador.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey key;
    private final long expirationMs;
    public JwtService(@Value("${jwt.secret}") String secret, @Value("${jwt.expiration}") long expirationMs) {
        if (secret == null || secret.getBytes(StandardCharsets.UTF_8).length < 32)
            throw new IllegalArgumentException("JWT_SECRET deve conter pelo menos 32 bytes aleatorios.");
        if (expirationMs <= 0) throw new IllegalArgumentException("JWT_EXPIRATION_MS deve ser positivo.");
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); this.expirationMs = expirationMs;
    }
    public String gerarToken(String login, String role) {
        Date now = new Date();
        return Jwts.builder().issuer("gerenciador2-java-v2").subject(login).claim("role", role)
                .issuedAt(now).expiration(new Date(now.getTime() + expirationMs)).signWith(key).compact();
    }
    public Claims extrairClaims(String token) {
        Claims claims = Jwts.parser().verifyWith(key).requireIssuer("gerenciador2-java-v2")
                .build().parseSignedClaims(token).getPayload();
        if (claims.getSubject() == null || claims.getSubject().isBlank() || claims.getExpiration() == null)
            throw new IllegalArgumentException("Token invalido.");
        return claims;
    }
}
