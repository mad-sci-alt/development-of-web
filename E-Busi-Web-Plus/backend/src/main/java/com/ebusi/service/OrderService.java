package com.ebusi.service;

import com.ebusi.entity.Order;
import com.ebusi.entity.OrderItem;
import com.ebusi.mapper.OrderMapper;
import com.ebusi.mapper.OrderItemMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private OrderItemMapper orderItemMapper;
    
    public List<Order> findByUserId(Long userId) {
        return orderMapper.findByUserId(userId);
    }
    
    public List<Order> findAll() {
        return orderMapper.findAll();
    }
    
    public Order findById(Long id) {
        return orderMapper.findById(id);
    }
    
    @Transactional
    public void createOrder(Order order, List<OrderItem> items) {
        order.setOrderNo("ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8));
        order.setStatus(0);
        orderMapper.insert(order);
        
        for (OrderItem item : items) {
            item.setOrderId(order.getId());
        }
        orderItemMapper.insertBatch(items);
    }
    
    public void updateOrder(Order order) {
        orderMapper.update(order);
    }
}

