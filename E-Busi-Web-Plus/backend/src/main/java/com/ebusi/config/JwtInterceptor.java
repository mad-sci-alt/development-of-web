package com.ebusi.config;

import com.ebusi.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 允许OPTIONS请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }
        
        String requestURI = request.getRequestURI();
        
        // 排除不需要认证的路径
        if (requestURI.contains("/auth/login") || 
            requestURI.contains("/auth/register") ||
            requestURI.contains("/products") ||
            requestURI.contains("/categories") ||
            requestURI.contains("/static/") ||
            requestURI.contains("/uploads/") ||
            requestURI.contains("/price-history/")) {
            return true;
        }
        
        // 文件上传接口需要认证，但允许OPTIONS请求
        if (requestURI.contains("/file/upload") && !"OPTIONS".equals(request.getMethod())) {
            // 继续检查token
        } else if (requestURI.contains("/file/")) {
            return true;
        }
        
        // 检查是否有token
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            if (jwtUtil.validateToken(token)) {
                return true;
            }
        }
        
        // 没有token或token无效，返回401
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        return false;
    }
}

