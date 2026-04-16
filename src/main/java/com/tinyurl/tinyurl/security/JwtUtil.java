package com.tinyurl.tinyurl.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
public class JwtUtil {
    private static final String SECRET_KEY = "my-super-secret-key-my-super-secret-key-must-be-long";
    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public static String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role) // Custom claim for roles
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hr
                .signWith(key)
                .compact();
    }

    /**
     * Parses and returns the full Claims object if valid.
     * Returns null if the token is expired or tampered with.
     */
    public static Claims validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException | IllegalArgumentException e) {
            // Log this error in a real app to debug expired vs invalid tokens
            return null;
        }
    }

    // Helper method to get just the username (Subject)
    public static String getUsername(Claims claims) {
        return claims.getSubject();
    }

    // Helper method to get the role
    public static String getRole(Claims claims) {
        return claims.get("role", String.class);
    }
}