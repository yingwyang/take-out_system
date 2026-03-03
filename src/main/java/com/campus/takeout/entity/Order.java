package com.campus.takeout.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Order {
    private Long id;
    private String orderNo;
    private Long userId;
    private Long shopId;
    private Long deliveryId;
    private BigDecimal totalAmount;
    private BigDecimal deliveryFee;
    private String remark;
    private String address;
    private String contactName;
    private String contactPhone;
    private Integer status;
    private Integer payStatus;
    private LocalDateTime payTime;
    private LocalDateTime acceptTime;
    private LocalDateTime deliveryTime;
    private LocalDateTime arriveTime;
    private LocalDateTime completeTime;
    private LocalDateTime cancelTime;
    private String cancelReason;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // 关联信息
    private User user;
    private Shop shop;
    private Delivery delivery;
    private List<OrderItem> orderItems;
    
    // 商家名称（用于展示）
    private String shopName;
    
    // 是否已评价
    private Integer isCommented;
}
