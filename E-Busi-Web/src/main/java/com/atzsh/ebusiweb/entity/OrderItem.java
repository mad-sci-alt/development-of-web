package com.atzsh.ebusiweb.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItem {
    private Integer id;
    private Integer orderId;
    private Integer goodsId;
    private Integer quantity;
    private BigDecimal price;
    
    // For display
    private String goodsname;
    private String image;
}
