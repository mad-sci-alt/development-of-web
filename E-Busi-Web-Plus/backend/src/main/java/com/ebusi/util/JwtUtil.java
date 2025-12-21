package com.ebusi.util;

import com.ebusi.config.JwtConfig;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
    
    @Autowired
    private JwtConfig jwtConfig;
    
    public String generateToken(Long userId, String username, String role) {
        return jwtConfig.generateToken(userId, username, role);
    }
    
    public Claims getClaimsFromToken(String token) {
        return jwtConfig.getClaimsFromToken(token);
    }
    
    public boolean validateToken(String token) {
        return jwtConfig.validateToken(token);
    }
    
    public Long getUserIdFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        return claims.get("userId", Long.class);
    }
    
    public String getRoleFromToken(String token) {
        Claims claims = getClaimsFromToken(token);
        return claims.get("role", String.class);
    }
}

