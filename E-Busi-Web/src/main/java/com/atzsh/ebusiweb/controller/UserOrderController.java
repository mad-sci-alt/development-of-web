package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.dto.Cart;
import com.atzsh.ebusiweb.dto.CartItem;
import com.atzsh.ebusiweb.entity.OrderItem;
import com.atzsh.ebusiweb.entity.Orders;
import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/order")
public class UserOrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            return "redirect:/cart";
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
        } catch (RuntimeException e) {
            model.addAttribute("msg", e.getMessage());
            return "error";
        }
        
        // Clear Cart
        cart.clear();
        
        return "redirect:/order/myOrders";
    }

    @PostMapping(value = "/checkout", produces = "application/json")
    @ResponseBody
    public Object checkoutJson(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return java.util.Map.of("error", "未登录");
        }
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            return java.util.Map.of("error", "购物车为空");
        }
        Orders order = new Orders();
        order.setUserId(user.getId());
        order.setTotalAmount(cart.getTotalAmount());
        order.setStatus(1);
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
        } catch (RuntimeException e) {
            return java.util.Map.of("error", e.getMessage());
        }
        cart.clear();
        return order;
    }

    @GetMapping("/myOrders")
    public String myOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        List<Orders> orders = orderService.findAllOrders(user.getId());
        model.addAttribute("orders", orders);
        return "myOrders";
    }

    @GetMapping(value = "/myOrders", produces = "application/json")
    @ResponseBody
    public List<Orders> myOrdersJson(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return java.util.Collections.emptyList();
        }
        List<Orders> orders = orderService.findAllOrders(user.getId());
        return orders;
    }
    
    @GetMapping("/detail/{id}")
    public String orderDetail(@PathVariable Integer id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        
        Orders order = orderService.findById(id);
        // Security check: ensure order belongs to user
        if (order != null && order.getUserId().equals(user.getId())) {
            model.addAttribute("order", order);
            return "orderDetail";
        } else {
            return "redirect:/order/myOrders";
        }
    }

    @GetMapping(value = "/detail/{id}", produces = "application/json")
    @ResponseBody
    public Object orderDetailJson(@PathVariable Integer id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return java.util.Map.of("error", "未登录");
        }
        Orders order = orderService.findById(id);
        if (order != null && order.getUserId().equals(user.getId())) {
            return order;
        } else {
            return java.util.Map.of("error", "无权访问");
        }
    }
}
