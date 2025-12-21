package com.ebusi.controller;

import com.ebusi.entity.Cart;
import com.ebusi.service.CartService;
import com.ebusi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @GetMapping
    public Map<String, Object> getCart(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        List<Cart> cartItems = cartService.findByUserId(userId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", cartItems);
        return result;
    }
    
    @PostMapping
    public Map<String, Object> addToCart(@RequestBody Cart cart, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        cart.setUserId(userId);
        cartService.addToCart(cart);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "添加成功");
        return result;
    }
    
    @DeleteMapping("/{id}")
    public Map<String, Object> deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result;
    }
}

