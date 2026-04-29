package com.jiajiao.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FavoritesVO {
    private Integer targetType;
    private LocalDateTime createdAt;
    private UserVO user;
    private TeacherProfileVO teacher;


}
