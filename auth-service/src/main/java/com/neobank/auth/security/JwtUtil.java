package com.neobank.auth.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import com.neobank.auth.entity.User;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET = "neobank-secret-neobank-secret-123456";

    // ✅ Generate signing key
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    // ✅ Generate JWT Token (with role)
    public String generateToken(User user) {

        return Jwts.builder()
                .setSubject(user.getEmail())     // ✅ FIX: use setSubject (not subject())
                .claim("role", user.getRole())   // ✅ store role
                .setIssuedAt(new Date())         // ✅ FIX: setIssuedAt
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(getSignKey())
                .compact();
    }

    // ✅ Extract email (username)
    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }

    // ✅ Extract role
    public String extractRole(String token) {
        return (String) getClaims(token).get("role");
    }

    // ✅ ✅ NEW: Validate Token (VERY IMPORTANT)
    public boolean validateToken(String token) {
        try {
            Claims claims = getClaims(token);

            // ✅ check if expired
            return !claims.getExpiration().before(new Date());

        } catch (Exception e) {
            System.out.println("❌ Token validation failed: " + e.getMessage());
            return false;
        }
    }

    // ✅ Get all claims safely
    private Claims getClaims(String token) {
        return Jwts.parser()   // ✅ FIX: use parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}