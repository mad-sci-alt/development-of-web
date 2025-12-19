package com.atzsh.ebusiweb.controller;

import com.atzsh.ebusiweb.entity.Goods;
import com.atzsh.ebusiweb.entity.User;
import com.atzsh.ebusiweb.service.GoodsService;
import com.atzsh.ebusiweb.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class IndexController {

    @Autowired
    private GoodsService goodsService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index(Model model, @RequestParam(required = false) String goodsname) {
        List<Goods> goodsList = goodsService.findGoods(goodsname);
        model.addAttribute("goodsList", goodsList);
        return "index";
    }

    @GetMapping(value = "/", produces = "application/json")
    @ResponseBody
    public List<Goods> indexJson(@RequestParam(required = false) String goodsname) {
        return goodsService.findGoods(goodsname);
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/";
        } else {
            model.addAttribute("msg", "Invalid username or password");
            return "login";
        }
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, Model model, RedirectAttributes redirectAttributes) {
        if (userService.register(user)) {
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/login";
        } else {
            model.addAttribute("msg", "Username already exists.");
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
