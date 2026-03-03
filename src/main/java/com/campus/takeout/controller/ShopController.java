package com.campus.takeout.controller;

import com.campus.takeout.entity.*;
import com.campus.takeout.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.List;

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
        
        model.addAttribute("shop", shop);
        model.addAttribute("dishes", dishes);
        model.addAttribute("orders", orders);
        model.addAttribute("user", user);
        
        return "shop/index";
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
}
