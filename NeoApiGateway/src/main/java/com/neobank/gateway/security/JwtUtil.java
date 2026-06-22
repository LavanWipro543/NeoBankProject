package com.neobank.gateway.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    // ✅ Must be 32+ characters
    private final String SECRET = "neobank-secret-neobank-secret-123456";

    // ✅ Generate Key
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // ✅ Extract Email from token
    public String extractEmail(String token) {
        return Jwts.parser()
                .setSigningKey(getSignKey())   // ✅ correct for compatibility
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}