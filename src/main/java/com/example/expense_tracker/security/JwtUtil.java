package com.example.expense_tracker.security;

import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    private static final Duration TOKEN_LIFETIME = Duration.ofHours(24);

    private final SecretKey signingKey;
    private final JwtParser parser;

    public JwtUtil(@Value("${app.jwt.secret}") String secret) {
        // A blank secret gives local runs a fresh key. Set JWT_SECRET to keep tokens valid across restarts.
        signingKey = secret.isBlank()
                ? Jwts.SIG.HS256.key().build()
                : Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        parser = Jwts.parser().verifyWith(signingKey).build();
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + TOKEN_LIFETIME.toMillis()))
                .signWith(signingKey, Jwts.SIG.HS256)
                .compact();
    }

    public String extractEmail(String token) {
        return parser.parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
