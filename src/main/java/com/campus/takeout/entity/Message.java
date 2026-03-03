package com.campus.takeout.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Message {
    private Long id;
    private Long userId;
    private Long shopId;
    private String title;
    private String content;
    private String reply;
    private LocalDateTime replyTime;
    private Integer status;
    private LocalDateTime createTime;
    
    // 关联用户
    private User user;
    
    // 关联商家
    private Shop shop;
}
