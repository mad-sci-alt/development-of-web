package com.atzsh.ebusiweb.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.HashMap;
import java.util.Map;

public class AdminLoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        if (session.getAttribute("admin") != null) {
            return true;
        }
        
        // 检查是否是API请求
        String requestURI = request.getRequestURI();
        if (requestURI.startsWith("/api/")) {
            // 返回JSON响应而不是重定向
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "未登录或登录已过期");
            
            ObjectMapper objectMapper = new ObjectMapper();
            response.getWriter().write(objectMapper.writeValueAsString(result));
            return false;
        } else {
            // 普通页面请求，使用重定向
            response.sendRedirect("/admin/login");
            return false;
        }
    }
}
