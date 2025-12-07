package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Orders;
import com.atzsh.ebusiweb.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orderList")
    public String orderList(Model model, @RequestParam(required = false) Integer userId) {
        // Here we reuse findAllOrders which can filter by userId. 
        // If we want to see all orders, userId should be null.
        List<Orders> orderList = orderService.findAllOrders(userId);
        model.addAttribute("orderList", orderList);
        return "admin/orderList";
    }
}
