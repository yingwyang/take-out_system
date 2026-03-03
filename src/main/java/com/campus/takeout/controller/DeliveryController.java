package com.campus.takeout.controller;

import com.campus.takeout.entity.*;
import com.campus.takeout.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
        
        // 获取我的配送订单
        List<Order> myOrders = orderMapper.selectByDeliveryId(delivery.getId());

        // 获取配送员统计
        Map<String, Object> stats = new HashMap<>();

        // 今日接单数
        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        long todayOrders = myOrders.stream()
                .filter(o -> o.getCreateTime() != null
                        && !o.getCreateTime().isBefore(todayStart)
                        && !o.getCreateTime().isAfter(todayEnd))
                .count();
        stats.put("todayOrders", todayOrders);

        // 今日收入（假设每单配送费5元）
        BigDecimal todayIncome = BigDecimal.valueOf(todayOrders * 5);
        stats.put("todayIncome", todayIncome);

        // 总接单数
        stats.put("totalOrders", delivery.getDeliveryCount() != null ? delivery.getDeliveryCount() : 0);

        // 待完成订单（状态3-配送中）
        long pendingOrders = myOrders.stream()
                .filter(o -> o.getStatus() != null && o.getStatus() == 3)
                .count();
        stats.put("pendingOrders", pendingOrders);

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

    @PostMapping("/order/deliver/{id}")
    @ResponseBody
    public String deliverOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"delivery".equals(user.getRole())) {
            return "error";
        }

        Order order = orderMapper.selectById(id);
        if (order == null) {
            return "订单不存在";
        }

        // 验证权限
        Delivery delivery = deliveryMapper.selectByUserId(user.getId());
        if (delivery == null || !order.getDeliveryId().equals(delivery.getId())) {
            return "无权操作此订单";
        }

        // 只能配送状态为3（配送中）的订单
        if (order.getStatus() != 3) {
            return "订单状态不正确";
        }

        // 更新订单状态为已送达（4），并设置送达时间
        if (orderMapper.updateStatusAndArriveTime(id, 4) > 0) {
            return "success";
        }
        return "error";
    }
}
