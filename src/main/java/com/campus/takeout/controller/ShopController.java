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
@RequestMapping("/shop")
public class ShopController {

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
    public String shopIndex(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (shop == null) {
            // 创建默认店铺信息
            shop = new Shop();
            shop.setUserId(user.getId());
            shop.setShopName(user.getRealName() + "的店铺");
            shopMapper.insert(shop);
        }
        
        // 获取店铺菜品
        List<Dish> dishes = dishMapper.selectByShopId(shop.getId());

        // 获取店铺订单
        List<Order> orders = orderMapper.selectByShopId(shop.getId());

        // 计算统计数据
        Map<String, Object> stats = new HashMap<>();

        // 今日订单数
        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        long todayOrders = orders.stream()
                .filter(o -> o.getCreateTime() != null
                        && !o.getCreateTime().isBefore(todayStart)
                        && !o.getCreateTime().isAfter(todayEnd))
                .count();
        stats.put("todayOrders", todayOrders);

        // 今日收入
        BigDecimal todayIncome = orders.stream()
                .filter(o -> o.getCreateTime() != null
                        && !o.getCreateTime().isBefore(todayStart)
                        && !o.getCreateTime().isAfter(todayEnd)
                        && o.getStatus() >= 2)
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.put("todayIncome", todayIncome);

        // 待处理订单（状态1-已支付待接单）
        long pendingOrders = orders.stream()
                .filter(o -> o.getStatus() != null && o.getStatus() == 1)
                .count();
        stats.put("pendingOrders", pendingOrders);

        // 菜品数量
        stats.put("dishCount", dishes.size());

        model.addAttribute("shop", shop);
        model.addAttribute("dishes", dishes);
        model.addAttribute("orders", orders);
        model.addAttribute("stats", stats);
        model.addAttribute("user", user);

        return "shop/index";
    }
    
    @GetMapping("/orders")
    public String orderManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        Shop shop = shopMapper.selectByUserId(user.getId());
        List<Order> orders = orderMapper.selectByShopId(shop.getId());
        
        model.addAttribute("orders", orders);
        model.addAttribute("user", user);
        
        return "shop/orders";
    }
    
    @GetMapping("/dishes")
    public String dishManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "redirect:/login";
        }
        
        Shop shop = shopMapper.selectByUserId(user.getId());
        List<Dish> dishes = dishMapper.selectByShopId(shop.getId());
        
        model.addAttribute("dishes", dishes);
        model.addAttribute("user", user);
        
        return "shop/dishes";
    }
    
    @PostMapping("/dish/add")
    @ResponseBody
    public String addDish(@RequestParam String dishName,
                         @RequestParam String dishDesc,
                         @RequestParam BigDecimal price,
                         @RequestParam BigDecimal originalPrice,
                         @RequestParam String category,
                         @RequestParam Integer stock,
                         HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }
        
        Shop shop = shopMapper.selectByUserId(user.getId());
        
        Dish dish = new Dish();
        dish.setShopId(shop.getId());
        dish.setDishName(dishName);
        dish.setDishDesc(dishDesc);
        dish.setPrice(price);
        dish.setOriginalPrice(originalPrice);
        dish.setCategory(category);
        dish.setStock(stock);
        dish.setStatus(1);
        
        if (dishMapper.insert(dish) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/dish/update/{id}")
    @ResponseBody
    public String updateDish(@PathVariable Long id,
                            @RequestParam String dishName,
                            @RequestParam String dishDesc,
                            @RequestParam BigDecimal price,
                            @RequestParam BigDecimal originalPrice,
                            @RequestParam String category,
                            @RequestParam Integer stock,
                            @RequestParam Integer status,
                            HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }
        
        Dish dish = dishMapper.selectById(id);
        if (dish == null) {
            return "error";
        }
        
        // 验证权限
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (!dish.getShopId().equals(shop.getId())) {
            return "error";
        }
        
        dish.setDishName(dishName);
        dish.setDishDesc(dishDesc);
        dish.setPrice(price);
        dish.setOriginalPrice(originalPrice);
        dish.setCategory(category);
        dish.setStock(stock);
        dish.setStatus(status);
        
        if (dishMapper.update(dish) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/dish/delete/{id}")
    @ResponseBody
    public String deleteDish(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }
        
        Dish dish = dishMapper.selectById(id);
        if (dish == null) {
            return "error";
        }
        
        // 验证权限
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (!dish.getShopId().equals(shop.getId())) {
            return "error";
        }
        
        if (dishMapper.deleteById(id) > 0) {
            return "success";
        }
        return "error";
    }

    @PostMapping("/dish/stock/{id}")
    @ResponseBody
    public String updateStock(@PathVariable Long id,
                              @RequestParam Integer stock,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }

        Dish dish = dishMapper.selectById(id);
        if (dish == null) {
            return "error";
        }

        // 验证权限
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (!dish.getShopId().equals(shop.getId())) {
            return "error";
        }

        if (stock < 0) {
            return "库存不能为负数";
        }

        dish.setStock(stock);

        if (dishMapper.update(dish) > 0) {
            return "success";
        }
        return "error";
    }

    @PostMapping("/dish/toggle/{id}")
    @ResponseBody
    public String toggleDishStatus(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }

        Dish dish = dishMapper.selectById(id);
        if (dish == null) {
            return "error";
        }

        // 验证权限
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (!dish.getShopId().equals(shop.getId())) {
            return "error";
        }

        // 切换状态：1->0 或 0->1
        dish.setStatus(dish.getStatus() == 1 ? 0 : 1);

        if (dishMapper.update(dish) > 0) {
            return "success";
        }
        return "error";
    }

    @PostMapping("/order/accept/{id}")
    @ResponseBody
    public String acceptOrder(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }
        
        Order order = orderMapper.selectById(id);
        if (order == null) {
            return "error";
        }
        
        // 验证权限
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (!order.getShopId().equals(shop.getId())) {
            return "error";
        }
        
        // 获取订单项并减少库存
        List<OrderItem> orderItems = orderItemMapper.selectByOrderId(id);
        for (OrderItem item : orderItems) {
            int result = dishMapper.decreaseStock(item.getDishId(), item.getQuantity());
            if (result == 0) {
                return "库存不足";
            }
        }
        
        // 更新订单状态为"商家已接单"
        if (orderMapper.updateStatus(id, 2) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/comment/reply/{id}")
    @ResponseBody
    public String replyComment(@PathVariable Long id,
                              @RequestParam String reply,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }
        
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            return "error";
        }
        
        // 验证权限（只能回复给商家的评价）
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (comment.getTargetType() != 1 || !comment.getTargetId().equals(shop.getId())) {
            return "error";
        }
        
        if (commentMapper.updateReply(id, reply) > 0) {
            return "success";
        }
        return "error";
    }
    
    @PostMapping("/update")
    @ResponseBody
    public String updateShop(@RequestParam String shopName,
                            @RequestParam String shopDesc,
                            @RequestParam String shopAddress,
                            @RequestParam String shopPhone,
                            @RequestParam String businessHours,
                            @RequestParam String category,
                            HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }
        
        Shop shop = shopMapper.selectByUserId(user.getId());
        if (shop == null) {
            return "error";
        }
        
        shop.setShopName(shopName);
        shop.setShopDesc(shopDesc);
        shop.setShopAddress(shopAddress);
        shop.setShopPhone(shopPhone);
        shop.setBusinessHours(businessHours);
        shop.setCategory(category);
        
        if (shopMapper.update(shop) > 0) {
            return "success";
        }
        return "error";
    }

    @PostMapping("/status/toggle")
    @ResponseBody
    public String toggleStatus(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }

        Shop shop = shopMapper.selectByUserId(user.getId());
        if (shop == null) {
            return "error";
        }

        // 切换状态：1->0 或 0->1（默认为1营业中）
        Integer currentStatus = shop.getStatus();
        Integer newStatus = (currentStatus == null || currentStatus == 1) ? 0 : 1;

        if (shopMapper.updateStatus(shop.getId(), newStatus) > 0) {
            return "success";
        }
        return "error";
    }

    @GetMapping("/messages")
    public String messageManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "redirect:/login";
        }

        Shop shop = shopMapper.selectByUserId(user.getId());
        if (shop == null) {
            return "redirect:/shop";
        }

        List<Message> messages = messageMapper.selectByShopId(shop.getId());
        model.addAttribute("messages", messages);
        model.addAttribute("shop", shop);
        model.addAttribute("user", user);

        return "shop/messages";
    }
    
    @GetMapping("/comments")
    public String commentManagement(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "redirect:/login";
        }

        Shop shop = shopMapper.selectByUserId(user.getId());
        if (shop == null) {
            return "redirect:/shop";
        }

        List<Comment> comments = commentMapper.selectByTarget(shop.getId(), 1);

        // 计算平均评分
        double avgRating = 5.0;
        if (comments != null && !comments.isEmpty()) {
            double sum = 0;
            int count = 0;
            for (Comment comment : comments) {
                if (comment.getRating() != null) {
                    sum += comment.getRating();
                    count++;
                }
            }
            if (count > 0) {
                avgRating = sum / count;
                // 保留一位小数
                avgRating = Math.round(avgRating * 10) / 10.0;
            }
        }

        model.addAttribute("comments", comments);
        model.addAttribute("shop", shop);
        model.addAttribute("user", user);
        model.addAttribute("avgRating", avgRating);

        return "shop/comments";
    }

    @PostMapping("/message/reply/{id}")
    @ResponseBody
    public String replyMessage(@PathVariable Long id,
                              @RequestParam String reply,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"shop".equals(user.getRole())) {
            return "error";
        }

        Shop shop = shopMapper.selectByUserId(user.getId());
        if (shop == null) {
            return "error";
        }

        // 验证该留言是否属于当前店铺
        Message message = messageMapper.selectById(id);
        if (message == null || !message.getShopId().equals(shop.getId())) {
            return "error";
        }

        if (messageMapper.updateReply(id, reply) > 0) {
            return "success";
        }
        return "error";
    }
}
