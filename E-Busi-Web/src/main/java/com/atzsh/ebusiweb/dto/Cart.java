package com.atzsh.ebusiweb.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Data
public class Cart {
    private Map<Integer, CartItem> items = new HashMap<>();
    private BigDecimal totalAmount = BigDecimal.ZERO;

    public void addItem(CartItem item) {
        if (items.containsKey(item.getGoods().getId())) {
            CartItem existingItem = items.get(item.getGoods().getId());
            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
        } else {
            items.put(item.getGoods().getId(), item);
        }
        recalculateTotal();
    }
    
    public void updateItem(Integer goodsId, Integer quantity) {
        if (items.containsKey(goodsId)) {
            CartItem item = items.get(goodsId);
            item.setQuantity(quantity);
            recalculateTotal();
        }
    }

    public void removeItem(Integer goodsId) {
        items.remove(goodsId);
        recalculateTotal();
    }
    
    public void clear() {
        items.clear();
        totalAmount = BigDecimal.ZERO;
    }

    private void recalculateTotal() {
        totalAmount = BigDecimal.ZERO;
        for (CartItem item : items.values()) {
            totalAmount = totalAmount.add(item.getSubtotal());
        }
    }
}
