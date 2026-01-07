package com.manikanda.auth_service.service;

import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

    private final String securityKey = "s8Jv7QyN4h1VtE6k2p9wB0DqF3aZcLxR5mUoA+KJH0E=";


    // public JWTService() {
    //     securityKey = generateSecurityKey();
    // }

    // public String generateSecurityKey() {
    //     try {
    //         KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
    //         SecretKey secretKey = keyGen.generateKey();
    //         return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    //     } catch (Exception e) {
    //         throw new RuntimeException("Error Generating Key", e);
    //     }
    // }

    public Key getKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(securityKey));
    }

    public String generateToken(Long id, String username) {
        System.out.println("Id: " + id);
        return Jwts.builder()
            .claim("userId", id)
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
            .signWith(getKey(), SignatureAlgorithm.HS256)
            .compact();
    }
}
