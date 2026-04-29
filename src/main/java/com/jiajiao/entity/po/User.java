package com.jiajiao.entity.po;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class User {
    private Long userId;
    private String username;
    private String email;
    private String password;
    private String phone;
    private String avatarUrl;
    private Integer role; // 0:学生; 1:老师; 2:管理员
    private String realName;
    private Integer gender; // 0:男性; 1:女性
    private Integer age;
    private String detailedAddress;
    private Integer status; // 0:正常; 1:禁用
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
}
