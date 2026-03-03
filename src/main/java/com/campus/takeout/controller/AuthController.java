package com.campus.takeout.controller;

import com.campus.takeout.entity.User;
import com.campus.takeout.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                       @RequestParam String password,
                       HttpSession session,
                       Model model) {
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            
            // 根据角色跳转到不同页面
            switch (user.getRole()) {
                case "admin":
                    return "redirect:/admin";
                case "student":
                    return "redirect:/student";
                case "shop":
                    return "redirect:/shop";
                case "delivery":
                    return "redirect:/delivery";
                default:
                    return "redirect:/";
            }
        } else {
            model.addAttribute("error", "用户名或密码错误，或账号未通过审核");
            return "login";
        }
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String role,
                          @RequestParam String realName,
                          @RequestParam String phone,
                          Model model) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        user.setRealName(realName);
        user.setPhone(phone);
        
        if (userService.register(user, role)) {
            model.addAttribute("message", "注册成功，请等待管理员审核");
            return "login";
        } else {
            model.addAttribute("error", "用户名已存在");
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
