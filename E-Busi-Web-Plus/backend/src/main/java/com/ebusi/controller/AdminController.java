package com.ebusi.controller;

import com.ebusi.entity.Product;
import com.ebusi.entity.User;
import com.ebusi.service.ProductService;
import com.ebusi.service.SystemConfigService;
import com.ebusi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private SystemConfigService systemConfigService;
    
    @GetMapping("/users")
    public Map<String, Object> getAllUsers() {
        try {
            List<User> users = userService.findAll();
            
            // 不返回密码字段，确保安全
            List<Map<String, Object>> userList = users.stream().map(user -> {
                Map<String, Object> userMap = new HashMap<>();
                userMap.put("id", user.getId());
                userMap.put("username", user.getUsername());
                userMap.put("email", user.getEmail() != null ? user.getEmail() : "");
                userMap.put("phone", user.getPhone() != null ? user.getPhone() : "");
                userMap.put("role", user.getRole() != null ? user.getRole() : "USER");
                userMap.put("createTime", user.getCreateTime());
                userMap.put("updateTime", user.getUpdateTime());
                return userMap;
            }).collect(java.util.stream.Collectors.toList());
            
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "查询成功");
            result.put("data", userList);
            return result;
        } catch (Exception e) {
            System.err.println("查询用户列表失败: " + e.getMessage());
            e.printStackTrace();
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "查询失败: " + e.getMessage());
            result.put("data", new java.util.ArrayList<>());
            return result;
        }
    }
    
    @DeleteMapping("/users/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result;
    }
    
    @GetMapping("/low-stock-products")
    public Map<String, Object> getLowStockProducts() {
        Integer threshold = systemConfigService.getStockThreshold();
        List<Product> allProducts = productService.findAll();
        List<Product> lowStockProducts = allProducts.stream()
                .filter(p -> p.getStock() <= threshold && p.getStatus() == 1)
                .collect(Collectors.toList());
        
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("products", lowStockProducts);
        dataMap.put("threshold", threshold);
        dataMap.put("count", lowStockProducts.size());
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", dataMap);
        return result;
    }
    
    @GetMapping("/stock-threshold")
    public Map<String, Object> getStockThreshold() {
        Integer threshold = systemConfigService.getStockThreshold();
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("threshold", threshold);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", dataMap);
        return result;
    }
    
    @PutMapping("/stock-threshold")
    public Map<String, Object> setStockThreshold(@RequestBody Map<String, Integer> params) {
        Integer threshold = params.get("threshold");
        if (threshold == null || threshold < 0) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 400);
            result.put("message", "阈值必须大于等于0");
            return result;
        }
        systemConfigService.setStockThreshold(threshold);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "设置成功");
        return result;
    }
    
    @PutMapping("/products/{id}/price")
    public Map<String, Object> updateProductPrice(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        try {
            BigDecimal newPrice = new BigDecimal(params.get("price").toString());
            String reason = params.get("reason") != null ? params.get("reason").toString() : "促销调价";
            
            if (newPrice.compareTo(BigDecimal.ZERO) < 0) {
                Map<String, Object> result = new HashMap<>();
                result.put("code", 400);
                result.put("message", "价格不能为负数");
                return result;
            }
            
            productService.updatePrice(id, newPrice, reason);
            
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "价格更新成功");
            return result;
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "价格更新失败: " + e.getMessage());
            return result;
        }
    }
}
