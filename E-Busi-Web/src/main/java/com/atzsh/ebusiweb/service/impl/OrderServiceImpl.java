package com.atzsh.ebusiweb.service.impl;

import com.atzsh.ebusiweb.entity.OrderItem;
import com.atzsh.ebusiweb.entity.Orders;
import com.atzsh.ebusiweb.mapper.GoodsMapper;
import com.atzsh.ebusiweb.mapper.OrdersMapper;
import com.atzsh.ebusiweb.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrdersMapper ordersMapper;

    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    public List<Orders> findAllOrders(Integer userId) {
        return ordersMapper.findAllOrders(userId);
    }

    @Override
    public Orders findById(Integer id) {
        return ordersMapper.findById(id);
    }

    @Override
    @Transactional
    public int createOrder(Orders order) {
        // 1. Create Order
        int result = ordersMapper.createOrder(order);
        
        // 2. Create OrderItems
        if (order.getOrderItems() != null) {
            for (OrderItem item : order.getOrderItems()) {
                item.setOrderId(order.getId());
                ordersMapper.createOrderItem(item);
                
                // 3. Decrease Stock
                int updateRows = goodsMapper.decreaseStock(item.getGoodsId(), item.getQuantity());
                if (updateRows <= 0) {
                    throw new RuntimeException("库存不足，商品ID: " + item.getGoodsId());
                }
            }
        }
        return result;
    }

    @Override
    public int updateStatus(Integer id, Integer status) {
        return ordersMapper.updateStatus(id, status);
    }
}
