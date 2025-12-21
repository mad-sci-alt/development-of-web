package com.ebusi.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Favorite {
    private Long id;
    private Long userId;
    private Long productId;
    private LocalDateTime createTime;
    // 关联查询的商品信息
    private String productName;
    private String productImage;
    private BigDecimal productPrice;
}

