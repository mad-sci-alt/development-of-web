package com.atzsh.ebusiweb.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Orders {
    private Integer id;
    private Integer userId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private Integer status; // 0:Unpaid, 1:Paid, 2:Done
    
    // For display
    private String username;
    private List<OrderItem> orderItems;
}
