package com.ebusi.mapper;

import com.ebusi.entity.Cart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CartMapper {
    List<Cart> findByUserId(@Param("userId") Long userId);
    Cart findByUserIdAndProductId(@Param("userId") Long userId, @Param("productId") Long productId);
    void insert(Cart cart);
    void update(Cart cart);
    void delete(@Param("id") Long id);
    void deleteByUserId(@Param("userId") Long userId);
}

