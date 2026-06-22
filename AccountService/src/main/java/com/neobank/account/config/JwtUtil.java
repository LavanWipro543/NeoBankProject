package com.neobank.account.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.JwtException;

import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    private final String SECRET = "neobank-secret-neobank-secret-123456";

    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // ✅ Extract Email (SAFE)
    public String extractEmail(String token) {
        try {
            Claims claims = getClaims(token);
            return claims != null ? claims.getSubject() : null;
        } catch (Exception e) {
            return null;
        }
    }

    // ✅ Extract Role (SAFE)
    public String extractRole(String token) {
        try {
            Claims claims = getClaims(token);
            return claims != null ? (String) claims.get("role") : null;
        } catch (Exception e) {
            return null;
        }
    }

    // ✅ Extract Claims (SAFE FIX 🔥)
    private Claims getClaims(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getSignKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException e) {
            System.out.println("Invalid JWT: " + e.getMessage());
            return null;
        }
    }
}