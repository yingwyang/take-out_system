package com.campus.takeout.entity;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Delivery {
    private Long id;
    private Long userId;
    private String workNo;
    private String idCard;
    private Integer deliveryCount;
    private BigDecimal rating;
    private Integer status;
    
    // 关联用户
    private User user;
}
