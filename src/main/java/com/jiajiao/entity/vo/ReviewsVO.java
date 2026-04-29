package com.jiajiao.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewsVO {
    /**
     * 评价ID
     */
    private Long reviewsId;

    /**
     * 关联订单ID
     */
    private Long orderId;

    /**
     * 评价人ID
     */
    private Long reviewerId;

    /**
     * 被评价人ID
     */
    private Long revieweeId;

    /**
     * 评价人角色
     * 0:学生 1：教师
     */
    private Integer role;

    /**
     * 评分(1-5)
     */
    private Integer rating;

    /**
     * 评价内容
     */
    private String content;

    /**
     * 是否匿名
     */
    private Boolean isAnonymous = false;

    /**
     * 回复内容
     */
    private String replyContent;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 关联订单号
     */
    private String orderNumber;

    /**
     * 评价人姓名
     */
    private String reviewerName;

    /**
     * 被评价人姓名
     */
    private String revieweeName;

}
