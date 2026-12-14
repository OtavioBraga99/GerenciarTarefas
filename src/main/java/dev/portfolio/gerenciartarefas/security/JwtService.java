package dev.portfolio.gerenciartarefas.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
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
    private final long expiration;

    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("$app.jwt.expiration") long expiration) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    public String gerarToken(String email) {
        Date agora = new Date();
        return Jwts.builder().subject(email).issuedAt(agora)
                .expiration(new Date(agora.getTime() + expiration)).signWith(key).compact();
    }

    public String extrairEmail(String token) {
        return claims(token).getSubject();
    }

    public boolean validar(String token, String email) {
        try {
            return email.equals(extrairEmail(token)) && claims(token).getExpiration().after(new Date());
        }
        catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public long getExpiration() {
        return expiration;
    }

    private Claims claims(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
}
