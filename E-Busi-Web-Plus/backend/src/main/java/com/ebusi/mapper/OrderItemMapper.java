package com.ebusi.mapper;

import com.ebusi.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface OrderItemMapper {
    List<OrderItem> findByOrderId(@Param("orderId") Long orderId);
    void insert(OrderItem orderItem);
    void insertBatch(@Param("items") List<OrderItem> items);
}

