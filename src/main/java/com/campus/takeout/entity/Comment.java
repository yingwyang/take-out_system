package com.campus.takeout.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;
    private Long orderId;
    private Long userId;
    private Long targetId;
    private Integer targetType;
    private Integer rating;
    private String content;
    private String reply;
    private LocalDateTime replyTime;
    private Integer isAnonymous;
    private LocalDateTime createTime;
    
    // 关联信息
    private User user;
    private Order order;
}
