package com.ebusi.controller;

import com.ebusi.entity.Product;
import com.ebusi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @GetMapping
    public Map<String, Object> findAll(@RequestParam(required = false) Long categoryId,
                                       @RequestParam(required = false) String keyword,
                                       @RequestParam(required = false) String name) {
        List<Product> products;
        
        // 优先使用name参数进行模糊查询（支持更灵活的搜索）
        if (name != null && !name.trim().isEmpty()) {
            products = productService.searchByName(name.trim());
        } else if (keyword != null && !keyword.trim().isEmpty()) {
            products = productService.searchByName(keyword.trim());
        } else if (categoryId != null) {
            products = productService.findByCategoryId(categoryId);
        } else {
            products = productService.findAll();
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", products);
        return result;
    }
    
    @GetMapping("/{id}")
    public Map<String, Object> findById(@PathVariable Long id) {
        Product product = productService.findById(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", product);
        return result;
    }
    
    @PostMapping
    public Map<String, Object> save(@RequestBody Product product) {
        productService.save(product);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "保存成功");
        return result;
    }
    
    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        productService.save(product);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "更新成功");
        return result;
    }
    
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        productService.delete(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result;
    }
}

