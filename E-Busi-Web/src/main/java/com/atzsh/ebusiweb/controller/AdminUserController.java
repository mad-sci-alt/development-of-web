package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private UserService userService;

    @GetMapping("/userList")
    public String userList(Model model, @RequestParam(required = false) String username) {
        List<User> userList;
        if (username != null && !username.isEmpty()) {
            userList = userService.searchUsers(username);
        } else {
            userList = userService.findAll();
        }
        model.addAttribute("userList", userList);
        return "admin/userList";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "redirect:/admin/userList";
    }
}
