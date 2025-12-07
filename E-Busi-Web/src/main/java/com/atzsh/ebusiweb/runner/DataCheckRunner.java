package com.atzsh.ebusiweb.runner;

import com.atzsh.ebusiweb.entity.AdminUser;
import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.mapper.AdminUserMapper;
import com.atzsh.ebusiweb.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataCheckRunner implements CommandLineRunner {

    @Autowired
    private AdminUserMapper adminUserMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> Checking Database Data...");
        
        try {
            // Check Admin
            AdminUser admin = adminUserMapper.login("admin", "123456");
            if (admin != null) {
                System.out.println(">>> Admin 'admin' found: ID=" + admin.getId());
            } else {
                System.out.println(">>> ERROR: Admin 'admin' NOT found!");
            }

            // Check User
            List<User> users = userMapper.findAll();
            System.out.println(">>> Total Users found: " + users.size());
            for (User user : users) {
                System.out.println(">>> User found: " + user.getUsername() + ", Password=" + user.getPassword());
            }
            
            if (users.isEmpty()) {
                System.out.println(">>> ERROR: No users found! Schema initialization might have failed.");
            }
        } catch (Exception e) {
            System.out.println(">>> ERROR during data check: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
