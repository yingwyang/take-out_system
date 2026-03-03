package com.campus.takeout.controller;

import com.campus.takeout.entity.User;
import com.campus.takeout.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage(HttpServletRequest request, HttpSession session) {
        // 如果已登录，直接跳转
        if (session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            return redirectByRole(user.getRole());
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                       @RequestParam String password,
                       @RequestParam(required = false) String rememberMe,
                       HttpSession session,
                       HttpServletResponse response,
                       Model model) {
        User user = userService.login(username, password);
        if (user != null) {
            session.setAttribute("user", user);
            
            // 如果勾选了记住我（checkbox选中时值为"on"），保存Cookie
            if ("on".equals(rememberMe)) {
                // 创建记住我Cookie，保存用户名和token
                String token = Base64.getEncoder().encodeToString(
                    (username + ":" + System.currentTimeMillis()).getBytes(StandardCharsets.UTF_8)
                );
                
                Cookie usernameCookie = new Cookie("remember_username", URLEncoder.encode(username, StandardCharsets.UTF_8));
                usernameCookie.setMaxAge(7 * 24 * 60 * 60); // 7天
                usernameCookie.setPath("/");
                response.addCookie(usernameCookie);
                
                Cookie tokenCookie = new Cookie("remember_token", token);
                tokenCookie.setMaxAge(7 * 24 * 60 * 60); // 7天
                tokenCookie.setPath("/");
                tokenCookie.setHttpOnly(true);
                response.addCookie(tokenCookie);
            } else {
                // 未勾选记住我，清除之前的Cookie
                Cookie usernameCookie = new Cookie("remember_username", null);
                usernameCookie.setMaxAge(0);
                usernameCookie.setPath("/");
                response.addCookie(usernameCookie);
                
                Cookie tokenCookie = new Cookie("remember_token", null);
                tokenCookie.setMaxAge(0);
                tokenCookie.setPath("/");
                response.addCookie(tokenCookie);
            }
            
            return redirectByRole(user.getRole());
        } else {
            model.addAttribute("error", "用户名或密码错误，或账号未通过审核");
            return "login";
        }
    }
    
    private String redirectByRole(String role) {
        switch (role) {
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
    public String logout(HttpSession session, HttpServletResponse response) {
        session.invalidate();
        
        // 清除记住我Cookie
        Cookie usernameCookie = new Cookie("remember_username", null);
        usernameCookie.setMaxAge(0);
        usernameCookie.setPath("/");
        response.addCookie(usernameCookie);
        
        Cookie tokenCookie = new Cookie("remember_token", null);
        tokenCookie.setMaxAge(0);
        tokenCookie.setPath("/");
        response.addCookie(tokenCookie);
        
        return "redirect:/login";
    }
}
