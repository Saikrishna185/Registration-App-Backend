package com.sk.app.registrationapp.security;

import com.sk.app.registrationapp.auth.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private final JwtUtil jwtUtil;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain chain)
            throws ServletException, IOException {
        
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                
                if ("AUTH_TOKEN".equals(cookie.getName())) {
                    
                    try {
                        Claims claims = jwtUtil.parseToken(cookie.getValue());
                        
                        String username = claims.getSubject();
                        String role = claims.get("role", String.class);
                        
                        UsernamePasswordAuthenticationToken authentication =
                                new UsernamePasswordAuthenticationToken(
                                        username,
                                        null,
                                        List.of(new SimpleGrantedAuthority("ROLE_" + role))
                                );
                        
                        SecurityContextHolder.getContext()
                                .setAuthentication(authentication);
                        
                    } catch (Exception e) {
                        SecurityContextHolder.clearContext();
                    }
                }
            }
        }
        
        chain.doFilter(request, response);
    }
}
