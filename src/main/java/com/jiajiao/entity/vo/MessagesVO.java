package com.jiajiao.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessagesVO {
    private Long messagesId;
    private Long senderId;//发送人Id
    private Long receiverId;//收信人Id
    private String content;//内容
    private Integer messageType;//消息类型0:文本 1：图片
    private Long relatedOrderId;
    private Integer isRead;//是否已读
    private LocalDateTime readAt;//阅读时间
    private LocalDateTime createdAt;//发送时间

    private Long userId;
    private String username;
    private String avatarUrl;
    private Integer role; // 0:学生; 1:老师; 2:管理员
}
