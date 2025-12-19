package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.dto.Cart;
import com.atzsh.ebusiweb.dto.CartItem;
import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.service.GoodsService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private GoodsService goodsService;

    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        model.addAttribute("cart", cart);
        return "cart";
    }

    @GetMapping(value = "", produces = "application/json")
    @ResponseBody
    public Cart viewCartJson(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @GetMapping("/add/{goodsId}")
    public String addToCart(@PathVariable Integer goodsId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        
        Goods goods = goodsService.findById(goodsId);
        if (goods != null) {
            cart.addItem(new CartItem(goods, 1));
        }
        
        return "redirect:/cart";
    }

    @GetMapping(value = "/add/{goodsId}", produces = "application/json")
    @ResponseBody
    public Cart addToCartJson(@PathVariable Integer goodsId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        Goods goods = goodsService.findById(goodsId);
        if (goods != null) {
            cart.addItem(new CartItem(goods, 1));
        }
        return cart;
    }
    
    @PostMapping("/update")
    public String updateCart(@RequestParam Integer goodsId, @RequestParam Integer quantity, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            if (quantity <= 0) {
                cart.removeItem(goodsId);
            } else {
                cart.updateItem(goodsId, quantity);
            }
        }
        return "redirect:/cart";
    }

    @PostMapping(value = "/update", produces = "application/json")
    @ResponseBody
    public Cart updateCartJson(@RequestParam Integer goodsId, @RequestParam Integer quantity, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            if (quantity <= 0) {
                cart.removeItem(goodsId);
            } else {
                cart.updateItem(goodsId, quantity);
            }
        }
        return cart;
    }

    @GetMapping("/remove/{goodsId}")
    public String removeFromCart(@PathVariable Integer goodsId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            cart.removeItem(goodsId);
        }
        return "redirect:/cart";
    }

    @GetMapping(value = "/remove/{goodsId}", produces = "application/json")
    @ResponseBody
    public Cart removeFromCartJson(@PathVariable Integer goodsId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            cart.removeItem(goodsId);
        }
        return cart;
    }
}
