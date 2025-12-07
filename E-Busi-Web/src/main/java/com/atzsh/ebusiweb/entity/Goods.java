package com.atzsh.ebusiweb.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Goods {
    private Integer id;
    private String goodsname;
    private BigDecimal price;
    private String image;
    private String description;
    private Integer typeId;
    private Integer storeCount;
    
    // For display
    private String typename;
}
