package com.ebusi.controller;

import com.ebusi.entity.PriceHistory;
import com.ebusi.service.PriceHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/price-history")
public class PriceHistoryController {
    
    @Autowired
    private PriceHistoryService priceHistoryService;
    
    @GetMapping("/product/{productId}")
    public Map<String, Object> getPriceHistory(@PathVariable Long productId) {
        List<PriceHistory> history = priceHistoryService.findByProductId(productId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", history);
        return result;
    }
}

