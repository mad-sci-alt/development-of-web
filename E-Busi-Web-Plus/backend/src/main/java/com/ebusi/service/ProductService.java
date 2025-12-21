package com.ebusi.service;

import com.ebusi.entity.Product;
import com.ebusi.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {
    
    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private PriceHistoryService priceHistoryService;
    
    public List<Product> findAll() {
        return productMapper.findAll();
    }
    
    public List<Product> findByCategoryId(Long categoryId) {
        return productMapper.findByCategoryId(categoryId);
    }
    
    public List<Product> searchByName(String keyword) {
        return productMapper.searchByName(keyword);
    }
    
    public Product findById(Long id) {
        return productMapper.findById(id);
    }
    
    @Transactional
    public void save(Product product) {
        if (product.getId() == null) {
            productMapper.insert(product);
        } else {
            // 检查价格是否变化
            Product existingProduct = productMapper.findById(product.getId());
            if (existingProduct != null && 
                existingProduct.getPrice() != null && 
                product.getPrice() != null &&
                existingProduct.getPrice().compareTo(product.getPrice()) != 0) {
                // 记录价格变化历史
                priceHistoryService.recordPriceChange(
                    product.getId(),
                    existingProduct.getPrice(),
                    product.getPrice(),
                    "价格调整"
                );
            }
            productMapper.update(product);
        }
    }
    
    @Transactional
    public void updatePrice(Long productId, java.math.BigDecimal newPrice, String reason) {
        try {
            Product product = productMapper.findById(productId);
            if (product == null) {
                throw new RuntimeException("商品不存在");
            }
            
            java.math.BigDecimal oldPrice = product.getPrice();
            if (oldPrice == null) {
                oldPrice = java.math.BigDecimal.ZERO;
            }
            
            // 更新商品价格
            product.setPrice(newPrice);
            productMapper.update(product);
            
            // 记录价格变化（如果价格有变化）
            if (oldPrice.compareTo(newPrice) != 0) {
                try {
                    priceHistoryService.recordPriceChange(productId, oldPrice, newPrice, reason);
                } catch (Exception e) {
                    // 如果价格历史记录失败，记录日志但不影响价格更新
                    System.err.println("记录价格历史失败: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            System.err.println("更新商品价格失败: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    public void delete(Long id) {
        productMapper.delete(id);
    }
}

