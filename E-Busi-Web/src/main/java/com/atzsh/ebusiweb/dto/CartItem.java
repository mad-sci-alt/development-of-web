package com.atzsh.ebusiweb.dto;

import com.atzsh.ebusiweb.entity.Goods;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItem {
    private Goods goods;
    private Integer quantity;
    private BigDecimal subtotal;

    public CartItem(Goods goods, Integer quantity) {
        this.goods = goods;
        this.quantity = quantity;
        this.subtotal = goods.getPrice().multiply(new BigDecimal(quantity));
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
        this.subtotal = goods.getPrice().multiply(new BigDecimal(quantity));
    }
}
