package com.jiajiao.entity.dto;

import lombok.Data;

@Data
public class UserDtO {
    private Long userId;
    private String username;
    private String queryContent;
    private Integer role;
    private Integer status;
}
