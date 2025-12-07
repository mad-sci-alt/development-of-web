package com.atzsh.ebusiweb.mapper;

import com.atzsh.ebusiweb.entity.OrderItem;
import com.atzsh.ebusiweb.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrdersMapper {
    List<Orders> findAllOrders(@Param("userId") Integer userId);
    
    Orders findById(Integer id);
    
    int createOrder(Orders order);
    
    int createOrderItem(OrderItem item);
    
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
    
    List<OrderItem> findOrderItemsByOrderId(Integer orderId);
}
