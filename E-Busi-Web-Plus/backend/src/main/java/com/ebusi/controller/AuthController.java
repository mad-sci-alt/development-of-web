package com.ebusi.controller;

import com.ebusi.entity.User;
import com.ebusi.service.UserService;
import com.ebusi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    StringRedisTemplate redisTemplate;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params) {
        System.out.println("收到登录请求，参数: " + params); // 调试日志

        String username = params.get("username");
        String password = params.get("password");

        if (username == null || username.trim().isEmpty()) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 400);
            result.put("message", "用户名不能为空");
            return result;
        }

        if (password == null || password.trim().isEmpty()) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 400);
            result.put("message", "密码不能为空");
            return result;
        }

        User user = userService.findByUsername(username);
        System.out.println("查询到的用户: " + (user != null ? user.getUsername() : "null")); // 调试日志

        if (user == null) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 401);
            result.put("message", "用户名不存在");
            return result;
        }

        System.out.println("数据库密码: " + user.getPassword() + ", 输入密码: " + password); // 调试日志

        if (user.getPassword() == null || !user.getPassword().equals(password)) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 401);
            result.put("message", "密码错误");
            return result;
        }

        String redisKey = "";

        try {
            String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
            System.out.println("生成token成功"); // 调试日志

            /// 嵌入redis存放token白名单信息
            redisKey = "user:login:" + user.getId();

            // value存 token，方便后续比对（防止多端登录互踢，或者允许共存，看业务策略）
            // 这里演示简单的存储，TimeUnit 建议和 JWT 保持一致
            // java.util.concurrent.TimeUnit🌟🌟
            redisTemplate.opsForValue().set(redisKey, token, 30, TimeUnit.MINUTES);

            System.out.println(">>> Token 已通过架构增强模式存入 Redis");

            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id", user.getId());
            userMap.put("username", user.getUsername());
            userMap.put("email", user.getEmail() != null ? user.getEmail() : "");
            userMap.put("phone", user.getPhone() != null ? user.getPhone() : "");
            userMap.put("role", user.getRole());

            Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("token", token);
            dataMap.put("user", userMap);

            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "登录成功");
            result.put("data", dataMap);

            System.out.println("登录成功，返回结果: " + result); // 调试日志
            return result;
        } catch (Exception e) {
            System.err.println("登录异常: " + e.getMessage());
            e.printStackTrace();
            Map<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "登录失败: " + e.getMessage());
            return result;
        }
    }

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        User existing = userService.findByUsername(user.getUsername());
        if (existing != null) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 400);
            result.put("message", "用户名已存在");
            return result;
        }

        userService.register(user);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "注册成功");
        return result;
    }
}

