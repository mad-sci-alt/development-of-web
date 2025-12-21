package com.ebusi.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String role; // USER, ADMIN
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

