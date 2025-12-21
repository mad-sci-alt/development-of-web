package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Orders;
import com.atzsh.ebusiweb.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public ResponseEntity<List<Orders>> getOrders(@RequestParam(required = false) Integer userId) {
        List<Orders> orderList = orderService.findAllOrders(userId);
        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<Orders> getOrderById(@PathVariable Integer id) {
        Orders order = orderService.findById(id);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }

    @PutMapping("/orders/{id}/status")
    public ResponseEntity<Map<String, Object>> updateOrderStatus(@PathVariable Integer id, @RequestParam Integer status) {
        Map<String, Object> response = new HashMap<>();
        try {
            orderService.updateStatus(id, status);
            response.put("success", true);
            response.put("message", "Order status updated successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to update order status: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
