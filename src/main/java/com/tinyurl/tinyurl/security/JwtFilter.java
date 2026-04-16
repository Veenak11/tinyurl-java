package com.tinyurl.tinyurl.security;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter 
{
   @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();

        // 1. Skip for public paths
        if (path.equals("/auth/login") || path.equals("/auth/register")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Validate Token
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            response.sendError(401, "Missing token");
            return;
        }

        String token = header.substring(7);
        Claims claims = JwtUtil.validateToken(token); 

        if (claims == null) {
            response.sendError(401, "Invalid token");
            return;
        }

        // 3. Simple Role Check
        String role = claims.get("role", String.class);
        if (path.startsWith("/admin") && !"ADMIN".equals(role)) {
            response.sendError(403, "Admin access required");
            return;
        }

        // If everything is fine, just move to the next step
        filterChain.doFilter(request, response);
    }
}