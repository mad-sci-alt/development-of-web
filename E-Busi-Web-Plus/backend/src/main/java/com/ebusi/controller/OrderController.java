package com.ebusi.controller;

import com.ebusi.entity.Order;
import com.ebusi.entity.OrderItem;
import com.ebusi.service.OrderService;
import com.ebusi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @GetMapping
    public Map<String, Object> findUserOrders(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        List<Order> orders = orderService.findByUserId(userId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", orders);
        return result;
    }
    
    @GetMapping("/all")
    public Map<String, Object> findAll() {
        List<Order> orders = orderService.findAll();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "查询成功");
        result.put("data", orders);
        return result;
    }
    
    @PostMapping
    public Map<String, Object> createOrder(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        Long userId = jwtUtil.getUserIdFromToken(token);
        
        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(new java.math.BigDecimal(params.get("totalAmount").toString()));
        order.setAddress((String) params.get("address"));
        order.setReceiver((String) params.get("receiver"));
        order.setPhone((String) params.get("phone"));
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> itemsData = (List<Map<String, Object>>) params.get("items");
        List<OrderItem> items = itemsData.stream().map(item -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(Long.valueOf(item.get("productId").toString()));
            orderItem.setProductName((String) item.get("productName"));
            orderItem.setProductImage((String) item.get("productImage"));
            orderItem.setPrice(new java.math.BigDecimal(item.get("price").toString()));
            orderItem.setQuantity(Integer.valueOf(item.get("quantity").toString()));
            orderItem.setSubtotal(new java.math.BigDecimal(item.get("subtotal").toString()));
            return orderItem;
        }).toList();
        
        orderService.createOrder(order, items);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "订单创建成功");
        result.put("data", order);
        return result;
    }
    
    @PutMapping("/{id}/pay")
    public Map<String, Object> payOrder(@PathVariable Long id) {
        Order order = orderService.findById(id);
        order.setStatus(1);
        orderService.updateOrder(order);
        
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "支付成功");
        return result;
    }
}

