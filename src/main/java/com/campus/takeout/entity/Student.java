package com.campus.takeout.entity;

import lombok.Data;

@Data
public class Student {
    private Long id;
    private Long userId;
    private String studentNo;
    private String dormitory;
    
    // 关联用户
    private User user;
}
