package com.atzsh.ebusiweb.service;

import com.atzsh.ebusiweb.entity.Orders;
import java.util.List;

public interface OrderService {
    List<Orders> findAllOrders(Integer userId);
    Orders findById(Integer id);
    int createOrder(Orders order); // Will handle OrderItems too
    int updateStatus(Integer id, Integer status);
}
