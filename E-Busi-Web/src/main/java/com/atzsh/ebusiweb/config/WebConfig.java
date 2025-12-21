package com.atzsh.ebusiweb.config;

import com.atzsh.ebusiweb.interceptor.AdminLoginInterceptor;
import com.atzsh.ebusiweb.interceptor.UserLoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowCredentials(true)
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Admin Interceptor
        registry.addInterceptor(new AdminLoginInterceptor())
                .addPathPatterns("/admin/**", "/api/admin/**")
                .excludePathPatterns("/admin/login", "/admin/logout", "/api/admin/login", "/api/admin/logout");

        // User Interceptor
        registry.addInterceptor(new UserLoginInterceptor())
                .addPathPatterns("/cart/**", "/order/**", "/api/cart/**", "/api/order/**");
    }
}
