package com.ebusi.mapper;

import com.ebusi.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface OrderMapper {
    List<Order> findByUserId(@Param("userId") Long userId);
    Order findById(@Param("id") Long id);
    Order findByOrderNo(@Param("orderNo") String orderNo);
    void insert(Order order);
    void update(Order order);
    List<Order> findAll();
}

