package com.campus.takeout.controller;

import com.campus.takeout.entity.*;
import com.campus.takeout.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryMapper deliveryMapper;
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private ShopMapper shopMapper;
    
    @Autowired
    private UserMapper userMapper;

    @GetMapping("")
    public String deliveryIndex(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        Delivery delivery = deliveryMapper.selectByUserId(user.getId());
        if (delivery == null) {
            // 创建默认配送员信息
            delivery = new Delivery();
            delivery.setUserId(user.getId());
            delivery.setStatus(1);
            deliveryMapper.insert(delivery);
        }
        
        // 获取配送员统计
        Map<String, Object> stats = new HashMap<>();
        stats.put("deliveryCount", delivery.getDeliveryCount());
        stats.put("rating", delivery.getRating());
        
        // 获取待配送订单（已支付/商家已接单的订单）
        // 这里简化处理，实际应该查询状态为1或2的订单
        
        // 获取我的配送订单
        List<Order> myOrders = orderMapper.selectByDeliveryId(delivery.getId());
        
        model.addAttribute("delivery", delivery);
        model.addAttribute("stats", stats);
        model.addAttribute("myOrders", myOrders);
        model.addAttribute("user", user);
        
        return "delivery/index";
    }
    
    @GetMapping("/orders")
    public String availableOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        // 查询所有待接单的订单（状态为1-已支付/待接单）
        List<Order> pendingOrders = orderMapper.selectPendingOrders();
        
        // 获取商家信息
        for (Order order : pendingOrders) {
            Shop shop = shopMapper.selectById(order.getShopId());
            if (shop != null) {
                order.setShopName(shop.getShopName());
            }
        }
        
        model.addAttribute("pendingOrders", pendingOrders);
        model.addAttribute("user", user);
        
        return "delivery/orders";
    }
    
    @PostMapping("/order/accept/{id}")
    @ResponseBody
    public String acceptOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "error";
        }
        
        Delivery delivery = deliveryMapper.selectByUserId(user.getId());
        
        Order order = orderMapper.selectById(id);
        if (order == null) {
            return "error";
        }
        
        // 验证订单状态（应该是商家已接单状态）
        if (order.getStatus() != 2) {
            return "error";
        }
        
        // 更新订单状态为"配送中"，并设置配送员
        order.setStatus(3);
        order.setDeliveryId(delivery.getId());
        
        if (orderMapper.updateStatusAndDelivery(order) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/order/complete/{id}")
    @ResponseBody
    public String completeOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "error";
        }
        
        Delivery delivery = deliveryMapper.selectByUserId(user.getId());
        
        Order order = orderMapper.selectById(id);
        if (order == null) {
            return "error";
        }
        
        // 验证权限
        if (!delivery.getId().equals(order.getDeliveryId())) {
            return "error";
        }
        
        // 验证订单状态（应该是配送中状态）
        if (order.getStatus() != 3) {
            return "error";
        }
        
        // 更新订单状态为"已送达"
        if (orderMapper.updateStatus(id, 4) > 0) {
            // 增加配送员配送次数
            deliveryMapper.incrementDeliveryCount(delivery.getId());
            return "success";
        }
        return "error";
    }
    
    @GetMapping("/records")
    public String deliveryRecords(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        Delivery delivery = deliveryMapper.selectByUserId(user.getId());
        if (delivery == null) {
            // 创建默认配送员信息
            delivery = new Delivery();
            delivery.setUserId(user.getId());
            delivery.setStatus(1);
            deliveryMapper.insert(delivery);
        }
        
        List<Order> myOrders = orderMapper.selectByDeliveryId(delivery.getId());
        if (myOrders == null) {
            myOrders = new java.util.ArrayList<>();
        }
        
        // 获取商家信息
        for (Order order : myOrders) {
            Shop shop = shopMapper.selectById(order.getShopId());
            if (shop != null) {
                order.setShopName(shop.getShopName());
            }
        }
        
        model.addAttribute("delivery", delivery);
        model.addAttribute("myOrders", myOrders);
        model.addAttribute("user", user);
        
        return "delivery/records";
    }
    
    @PostMapping("/status/update")
    @ResponseBody
    public String updateStatus(@RequestParam Integer status, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "error";
        }
        
        Delivery delivery = deliveryMapper.selectByUserId(user.getId());
        delivery.setStatus(status);
        
        if (deliveryMapper.update(delivery) > 0) {
            return "success";
        }
        return "error";
    }
}
