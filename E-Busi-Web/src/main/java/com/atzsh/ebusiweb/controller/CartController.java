package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.dto.Cart;
import com.atzsh.ebusiweb.dto.CartItem;
import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.service.GoodsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private GoodsService goodsService;

    // 查看购物车
    @GetMapping
    public ResponseEntity<Cart> viewCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        return ResponseEntity.ok(cart);
    }

    // 添加商品到购物车
    @PostMapping("/add/{goodsId}")
    public ResponseEntity<Cart> addToCart(@PathVariable Integer goodsId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        
        Goods goods = goodsService.findById(goodsId);
        if (goods != null) {
            cart.addItem(new CartItem(goods, 1));
        }
        
        return ResponseEntity.ok(cart);
    }
    
    // 更新购物车商品数量
    @PostMapping("/update")
    public ResponseEntity<Cart> updateCart(@RequestParam Integer goodsId, @RequestParam Integer quantity, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            if (quantity <= 0) {
                cart.removeItem(goodsId);
            } else {
                cart.updateItem(goodsId, quantity);
            }
        }
        return ResponseEntity.ok(cart);
    }

    // 从购物车删除商品
    @DeleteMapping("/remove/{goodsId}")
    public ResponseEntity<Cart> removeFromCart(@PathVariable Integer goodsId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            cart.removeItem(goodsId);
        }
        return ResponseEntity.ok(cart);
    }
}
