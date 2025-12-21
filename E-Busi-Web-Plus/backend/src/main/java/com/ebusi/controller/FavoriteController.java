package com.ebusi.controller;

import com.ebusi.entity.Favorite;
import com.ebusi.service.FavoriteService;
import com.ebusi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/favorites")
public class FavoriteController {
    
    @Autowired
    private FavoriteService favoriteService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @GetMapping
    public Map<String, Object> getFavorites(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        List<Favorite> favorites = favoriteService.findByUserId(userId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", favorites);
        return result;
    }
    
    @PostMapping
    public Map<String, Object> addFavorite(@RequestBody Favorite favorite, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        favorite.setUserId(userId);
        favoriteService.addFavorite(favorite);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "添加成功");
        return result;
    }
    
    @DeleteMapping("/{productId}")
    public Map<String, Object> removeFavorite(@PathVariable Long productId, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        favoriteService.removeFavorite(userId, productId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result;
    }
}

