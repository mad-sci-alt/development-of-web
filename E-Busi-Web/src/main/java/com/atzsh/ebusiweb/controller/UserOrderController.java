package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.dto.Cart;
import com.atzsh.ebusiweb.dto.CartItem;
import com.atzsh.ebusiweb.entity.OrderItem;
import com.atzsh.ebusiweb.entity.Orders;
import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/order")
public class UserOrderController {

    @Autowired
    private OrderService orderService;

    // ????
    @PostMapping("/checkout")
    public ResponseEntity<Map<String, Object>> checkout(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.put("success", false);
            response.put("message", "???");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            response.put("success", false);
            response.put("message", "?????");
            return ResponseEntity.badRequest().body(response);
        }
        
        // Create Order
        Orders order = new Orders();
        order.setUserId(user.getId());
        order.setTotalAmount(cart.getTotalAmount());
        order.setStatus(1); // 1: Paid (Mocking payment success immediately)
        
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems().values()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setGoodsId(cartItem.getGoods().getId());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getGoods().getPrice());
            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);
        
        try {
            orderService.createOrder(order);
            // Clear Cart
            cart.clear();
            
            response.put("success", true);
            response.put("message", "??????");
            response.put("order", order);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    // ????????
    @GetMapping("/myOrders")
    public ResponseEntity<Map<String, Object>> myOrders(HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.put("success", false);
            response.put("message", "???");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        
        List<Orders> orders = orderService.findAllOrders(user.getId());
        response.put("success", true);
        response.put("orders", orders);
        return ResponseEntity.ok(response);
    }
    
    // ??????
    @GetMapping("/detail/{id}")
    public ResponseEntity<Map<String, Object>> orderDetail(@PathVariable Integer id, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.put("success", false);
            response.put("message", "???");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        
        Orders order = orderService.findById(id);
        // Security check: ensure order belongs to user
        if (order != null && order.getUserId().equals(user.getId())) {
            response.put("success", true);
            response.put("order", order);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "????");
            return ResponseEntity.badRequest().body(response);
        }
    }
}
