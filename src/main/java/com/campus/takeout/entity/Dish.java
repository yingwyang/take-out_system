package com.campus.takeout.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Dish {
    private Long id;
    private Long shopId;
    private String dishName;
    private String dishDesc;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String dishImage;
    private String category;
    private Integer stock;
    private Integer salesCount;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // 关联商家
    private Shop shop;
    
    // 商家名称（用于搜索展示）
    private String shopName;
}
