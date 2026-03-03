package com.campus.takeout.entity;

import lombok.Data;

@Data
public class Admin {
    private Long id;
    private Long userId;
    private Integer adminLevel;
    
    // 关联用户
    private User user;
}
