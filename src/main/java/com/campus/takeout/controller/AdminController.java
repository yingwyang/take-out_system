package com.campus.takeout.controller;

import com.campus.takeout.entity.*;
import com.campus.takeout.mapper.*;
import com.campus.takeout.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private MessageMapper messageMapper;
    
    @Autowired
    private ShopMapper shopMapper;
    
    @Autowired
    private CommentMapper commentMapper;

    @GetMapping("")
    public String adminIndex(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        // 统计数据
        Map<String, Object> stats = new HashMap<>();
        
        // 用户统计
        List<User> allUsers = userMapper.selectAll();
        long studentCount = allUsers.stream().filter(u -> "student".equals(u.getRole())).count();
        long shopCount = allUsers.stream().filter(u -> "shop".equals(u.getRole())).count();
        long deliveryCount = allUsers.stream().filter(u -> "delivery".equals(u.getRole())).count();
        long pendingUsers = allUsers.stream().filter(u -> u.getStatus() == 0).count();
        
        stats.put("studentCount", studentCount);
        stats.put("shopCount", shopCount);
        stats.put("deliveryCount", deliveryCount);
        stats.put("pendingUsers", pendingUsers);
        stats.put("totalUsers", allUsers.size());
        
        // 订单统计
        // 这里简化处理，实际应该查询订单表
        stats.put("totalOrders", 0);
        stats.put("todayOrders", 0);
        
        // 留言统计
        List<Message> unrepliedMessages = messageMapper.selectUnreplied();
        stats.put("unrepliedMessages", unrepliedMessages.size());
        
        model.addAttribute("stats", stats);
        model.addAttribute("user", user);
        
        return "admin/index";
    }
    
    @GetMapping("/users")
    public String userManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        List<User> users = userMapper.selectAll();
        model.addAttribute("users", users);
        model.addAttribute("user", user);
        
        return "admin/users";
    }
    
    @PostMapping("/user/approve/{id}")
    @ResponseBody
    public String approveUser(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "error";
        }
        
        if (userService.updateStatus(id, 1)) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/user/reject/{id}")
    @ResponseBody
    public String rejectUser(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "error";
        }
        
        if (userService.updateStatus(id, 2)) {
            return "success";
        }
        return "error";
    }
    
    @GetMapping("/orders")
    public String orderManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        // 这里应该查询所有订单
        model.addAttribute("user", user);
        
        return "admin/orders";
    }
    
    @GetMapping("/messages")
    public String messageManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        List<Message> messages = messageMapper.selectAll();
        model.addAttribute("messages", messages);
        model.addAttribute("user", user);
        
        return "admin/messages";
    }
    
    @PostMapping("/message/reply/{id}")
    @ResponseBody
    public String replyMessage(@PathVariable Long id, 
                              @RequestParam String reply,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "error";
        }
        
        if (messageMapper.updateReply(id, reply) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/message/delete/{id}")
    @ResponseBody
    public String deleteMessage(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "error";
        }
        
        if (messageMapper.deleteById(id) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/user/delete/{id}")
    @ResponseBody
    public String deleteUser(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            return "error";
        }
        
        // 不能删除自己
        if (user.getId().equals(id)) {
            return "不能删除当前登录账号";
        }
        
        if (userMapper.deleteById(id) > 0) {
            return "success";
        }
        return "error";
    }
}
