package com.ebusi.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Order {
    private Long id;
    private String orderNo;
    private Long userId;
    private BigDecimal totalAmount;
    private Integer status; // 0:待支付 1:已支付 2:已发货 3:已完成 4:已取消
    private String address;
    private String receiver;
    private String phone;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

