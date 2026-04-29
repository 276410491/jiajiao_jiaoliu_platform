package com.jiajiao.entity.dto;

import lombok.Data;

@Data
public class FavoritesDtO {
    private Integer targetType;
    private Long targetId;
    private String queryContent;
}
