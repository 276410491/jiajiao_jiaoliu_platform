package com.jiajiao.entity.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserVO {
    private Long userId;
    private String username;
    private String email;
    private String phone;
    private String avatarUrl;
    private Integer role;//0学生，1教师，2管理员
    private String realName;//真实姓名
    private Integer gender;
    private Integer age;
    private String detailedAddress;
    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
    private Integer status;
}