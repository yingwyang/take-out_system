package com.campus.takeout.controller;

import com.campus.takeout.entity.*;
import com.campus.takeout.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private ShopMapper shopMapper;
    
    @Autowired
    private DishMapper dishMapper;
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private OrderItemMapper orderItemMapper;
    
    @Autowired
    private CommentMapper commentMapper;
    
    @Autowired
    private MessageMapper messageMapper;

    @GetMapping("")
    public String studentIndex(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        // 获取所有营业中的商家
        List<Shop> shops = shopMapper.selectActiveShops();
        model.addAttribute("shops", shops);
        model.addAttribute("user", user);
        
        return "student/index";
    }
    
    @GetMapping("/shop/{id}")
    public String shopDetail(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "redirect:/login";
        }

        Shop shop = shopMapper.selectById(id);
        // 检查店铺是否休息中
        if (shop != null && shop.getStatus() != null && shop.getStatus() == 0) {
            return "redirect:/student";
        }
        List<Dish> dishes = dishMapper.selectActiveByShopId(id);
        List<Message> messages = messageMapper.selectByShopId(id);
        List<Comment> comments = commentMapper.selectByTarget(id, 1); // 1 = 店铺评价

        // 计算店铺平均评分
        double avgRating = 0.0;
        int commentCount = 0;
        if (comments != null && !comments.isEmpty()) {
            int totalRating = 0;
            for (Comment comment : comments) {
                if (comment.getRating() != null) {
                    totalRating += comment.getRating();
                    commentCount++;
                }
            }
            if (commentCount > 0) {
                avgRating = (double) totalRating / commentCount;
            }
        }

        model.addAttribute("shop", shop);
        model.addAttribute("dishes", dishes);
        model.addAttribute("messages", messages);
        model.addAttribute("comments", comments);
        model.addAttribute("user", user);
        model.addAttribute("avgRating", String.format("%.1f", avgRating));
        model.addAttribute("commentCount", commentCount);

        return "student/shop-detail";
    }
    
    @GetMapping("/orders")
    public String myOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "redirect:/login";
        }

        List<Order> orders = orderMapper.selectByUserId(user.getId());
        
        // 检查每个订单是否已评价
        for (Order order : orders) {
            int commentCount = commentMapper.countByOrderId(order.getId());
            order.setIsCommented(commentCount > 0 ? 1 : 0);
        }
        
        model.addAttribute("orders", orders);
        model.addAttribute("user", user);

        return "student/order-list";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                        @RequestParam(required = false, defaultValue = "all") String type,
                        HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "redirect:/login";
        }

        model.addAttribute("keyword", keyword);
        model.addAttribute("type", type);
        model.addAttribute("user", user);

        if ("shop".equals(type)) {
            // 只搜索店铺
            List<Shop> shops = shopMapper.searchByName(keyword);
            model.addAttribute("shops", shops);
            model.addAttribute("dishes", null);
        } else if ("food".equals(type)) {
            // 只搜索食物
            List<Dish> dishes = dishMapper.searchByName(keyword);
            model.addAttribute("shops", null);
            model.addAttribute("dishes", dishes);
        } else {
            // 搜索全部
            List<Shop> shops = shopMapper.searchByName(keyword);
            List<Dish> dishes = dishMapper.searchByName(keyword);
            model.addAttribute("shops", shops);
            model.addAttribute("dishes", dishes);
        }

        return "student/search-result";
    }

    @PostMapping("/order/create")
    @ResponseBody
    public String createOrder(@RequestParam Long shopId,
                             @RequestParam String address,
                             @RequestParam String contactName,
                             @RequestParam String contactPhone,
                             @RequestParam String remark,
                             @RequestParam("dishIds") List<Long> dishIds,
                             @RequestParam("quantities") List<Integer> quantities,
                             HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "error";
        }
        
        // 先检查库存并计算总金额
        BigDecimal totalAmount = new BigDecimal("2.00"); // 配送费
        for (int i = 0; i < dishIds.size(); i++) {
            Dish dish = dishMapper.selectById(dishIds.get(i));
            if (dish != null) {
                // 检查库存
                if (dish.getStock() == null || dish.getStock() < quantities.get(i)) {
                    return "库存不足：" + dish.getDishName() + "（剩余" + (dish.getStock() != null ? dish.getStock() : 0) + "份）";
                }
                totalAmount = totalAmount.add(dish.getPrice().multiply(new BigDecimal(quantities.get(i))));
            }
        }
        
        // 创建订单
        Order order = new Order();
        order.setOrderNo("ORD" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setUserId(user.getId());
        order.setShopId(shopId);
        order.setAddress(address);
        order.setContactName(contactName);
        order.setContactPhone(contactPhone);
        order.setRemark(remark);
        order.setStatus(0); // 待支付
        order.setPayStatus(0);
        order.setDeliveryFee(new BigDecimal("2.00"));
        order.setTotalAmount(totalAmount);
        
        orderMapper.insert(order);
        
        // 创建订单明细
        for (int i = 0; i < dishIds.size(); i++) {
            Dish dish = dishMapper.selectById(dishIds.get(i));
            if (dish != null) {
                OrderItem item = new OrderItem();
                item.setOrderId(order.getId());
                item.setDishId(dish.getId());
                item.setDishName(dish.getDishName());
                item.setDishImage(dish.getDishImage());
                item.setPrice(dish.getPrice());
                item.setQuantity(quantities.get(i));
                item.setSubtotal(dish.getPrice().multiply(new BigDecimal(quantities.get(i))));
                
                orderItemMapper.insert(item);
            }
        }
        
        return "success";
    }
    
    @PostMapping("/order/cancel/{id}")
    @ResponseBody
    public String cancelOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "error";
        }
        
        Order order = orderMapper.selectById(id);
        if (order != null && order.getUserId().equals(user.getId())) {
            orderMapper.updateStatus(id, 6); // 已取消
            return "success";
        }
        
        return "error";
    }
    
    @PostMapping("/order/pay/{id}")
    @ResponseBody
    public String payOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "error";
        }
        
        Order order = orderMapper.selectById(id);
        if (order != null && order.getUserId().equals(user.getId()) && order.getStatus() == 0) {
            orderMapper.updateStatus(id, 1); // 已支付/待接单
            return "success";
        }
        
        return "error";
    }
    
    @PostMapping("/order/complete/{id}")
    @ResponseBody
    public String completeOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "error";
        }
        
        Order order = orderMapper.selectById(id);
        if (order != null && order.getUserId().equals(user.getId()) && order.getStatus() == 4) {
            orderMapper.updateStatusAndCompleteTime(id, 5); // 已完成，同时设置完成时间
            return "success";
        }
        
        return "error";
    }
    
    @PostMapping("/comment/create")
    @ResponseBody
    public String createComment(@RequestParam Long orderId,
                               @RequestParam Long targetId,
                               @RequestParam Integer targetType,
                               @RequestParam Integer rating,
                               @RequestParam String content,
                               HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "error";
        }
        
        // 检查该订单是否已评价过
        List<Comment> existingComments = commentMapper.selectByOrderId(orderId);
        if (existingComments != null && !existingComments.isEmpty()) {
            return "already_commented";
        }
        
        Comment comment = new Comment();
        comment.setOrderId(orderId);
        comment.setUserId(user.getId());
        comment.setTargetId(targetId);
        comment.setTargetType(targetType);
        comment.setRating(rating);
        comment.setContent(content);
        comment.setIsAnonymous(0);
        
        commentMapper.insert(comment);
        
        return "success";
    }
    
    @PostMapping("/message/create")
    @ResponseBody
    public String createMessage(@RequestParam Long shopId,
                               @RequestParam String content,
                               HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"student".equals(user.getRole())) {
            return "error";
        }

        Message message = new Message();
        message.setUserId(user.getId());
        message.setShopId(shopId);
        message.setTitle("店铺留言");
        message.setContent(content);

        messageMapper.insert(message);

        return "success";
    }
}
