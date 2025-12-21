package com.ebusi.mapper;

import com.ebusi.entity.PriceHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface PriceHistoryMapper {
    List<PriceHistory> findByProductId(@Param("productId") Long productId);
    void insert(PriceHistory priceHistory);
}

