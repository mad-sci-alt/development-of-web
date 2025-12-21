package com.ebusi.service;

import com.ebusi.entity.PriceHistory;
import com.ebusi.mapper.PriceHistoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceHistoryService {
    
    @Autowired
    private PriceHistoryMapper priceHistoryMapper;
    
    public List<PriceHistory> findByProductId(Long productId) {
        return priceHistoryMapper.findByProductId(productId);
    }
    
    public void recordPriceChange(Long productId, java.math.BigDecimal oldPrice, 
                                  java.math.BigDecimal newPrice, String reason) {
        PriceHistory history = new PriceHistory();
        history.setProductId(productId);
        history.setOldPrice(oldPrice);
        history.setNewPrice(newPrice);
        history.setChangeReason(reason != null ? reason : "价格调整");
        priceHistoryMapper.insert(history);
    }
}

