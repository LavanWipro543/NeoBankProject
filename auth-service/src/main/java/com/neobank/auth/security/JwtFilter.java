package com.neobank.auth.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        // ✅ 1. Check header exists and starts with Bearer
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            // ✅ 2. Extract data from token
            String email = jwtUtil.extractEmail(token);
            String role = jwtUtil.extractRole(token);

            // ✅ 3. Prevent re-authentication
            if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // ✅ 4. Validate token (IMPORTANT)
                if (jwtUtil.validateToken(token)) {

                    // ✅ 5. Fix role format
                    role = role.toUpperCase();

                    String authority = role.startsWith("ROLE_")
                            ? role
                            : "ROLE_" + role;

                    // ✅ 6. Create authentication object
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    email,
                                    null,
                                    Collections.singletonList(
                                            new SimpleGrantedAuthority(authority)
                                    )
                            );

                    // ✅ 7. Set authentication
                    SecurityContextHolder.getContext().setAuthentication(authentication);

                    System.out.println("✅ JWT AUTH USER: " + email);
                    System.out.println("✅ JWT AUTHORITY: " + authority);
                }
            }

        } catch (Exception e) {
            // ❌ Don't just print → handle properly
            System.out.println("❌ Invalid JWT token: " + e.getMessage());

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // ✅ 8. Continue filter chain
        filterChain.doFilter(request, response);
    }
}