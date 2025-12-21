package com.ebusi.service;

import com.ebusi.entity.Cart;
import com.ebusi.mapper.CartMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    
    @Autowired
    private CartMapper cartMapper;
    
    public List<Cart> findByUserId(Long userId) {
        return cartMapper.findByUserId(userId);
    }
    
    public void addToCart(Cart cart) {
        Cart existing = cartMapper.findByUserIdAndProductId(cart.getUserId(), cart.getProductId());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + cart.getQuantity());
            cartMapper.update(existing);
        } else {
            cartMapper.insert(cart);
        }
    }
    
    public void updateCart(Cart cart) {
        cartMapper.update(cart);
    }
    
    public void deleteCart(Long id) {
        cartMapper.delete(id);
    }
    
    public void clearCart(Long userId) {
        cartMapper.deleteByUserId(userId);
    }
}

