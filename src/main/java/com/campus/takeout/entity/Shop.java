package com.campus.takeout.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Shop {
    private Long id;
    private Long userId;
    private String shopName;
    private String shopDesc;
    private String shopAddress;
    private String shopPhone;
    private String shopImage;
    private String businessHours;
    private BigDecimal rating;
    private Integer salesCount;
    private String category;
    
    // 关联用户
    private User user;
}
