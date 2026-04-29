package com.jiajiao.entity.po;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Favorites {
    private Long favoritesId;
    private Long userId;
    private Integer targetType;
    private Long targetId;
    private LocalDateTime createdAt;

    //关联属性
    private User user;
    private TeacherProfile teacher;
}
