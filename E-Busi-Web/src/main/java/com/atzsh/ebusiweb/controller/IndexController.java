package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.service.GoodsService;
import com.atzsh.ebusiweb.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class IndexController {

    @Autowired
    private GoodsService goodsService;

    @Autowired
    private UserService userService;

    // 获取商品列表API
    @GetMapping("/goods")
    public ResponseEntity<List<Goods>> getGoods(@RequestParam(required = false) String goodsname) {
        List<Goods> goodsList = goodsService.findGoods(goodsname);
        return ResponseEntity.ok(goodsList);
    }

    // 用户登录API
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("user", user);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    // 用户注册API
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestParam String username, @RequestParam String password, @RequestParam String email, @RequestParam String phone) {
        Map<String, Object> response = new HashMap<>();
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        
        if (userService.register(user)) {
            response.put("success", true);
            response.put("message", "Registration successful! Please login.");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Username already exists.");
            return ResponseEntity.badRequest().body(response);
        }
    }

    // 用户登出API
    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Logout successful");
        return ResponseEntity.ok(response);
    }
}