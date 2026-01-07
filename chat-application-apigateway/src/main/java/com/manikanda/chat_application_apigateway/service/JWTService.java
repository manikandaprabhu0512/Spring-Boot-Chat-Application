package com.manikanda.chat_application_apigateway.service;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

import io.jsonwebtoken.Claims;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTService {

    private final String securityKey = "s8Jv7QyN4h1VtE6k2p9wB0DqF3aZcLxR5mUoA+KJH0E=";

    public Key getKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(securityKey));
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Long extractUserId(String token) {
        return extractClaim(token, claims -> {
            Number id = claims.get("userId", Number.class);
            return id != null ? id.longValue() : null;
        });
    }

    private <T> T extractClaim(String token, Function<Claims, T> resolver) {
        return resolver.apply(extractAllClaims(token));
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token) { 
        return !isTokenExpired(token); 
    }

    private boolean isTokenExpired(String token) { 
        return extractExpiration(token).before(new Date()); 
    }

    private Date extractExpiration(String token) { 
        return extractClaim(token, Claims::getExpiration); 
    }
}
