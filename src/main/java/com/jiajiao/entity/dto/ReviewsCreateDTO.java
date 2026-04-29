package com.jiajiao.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
public class ReviewsCreateDTO {
    /**
     * 评价ID
     */
    private Long reviewsId;

    /**
     * 关联订单ID
     */
    @NotNull
    private Long orderId;

    /**
     * 评价人ID
     */
    @NotNull
    private Long reviewerId;

    /**
     * 被评价人ID
     */
    @NotNull
    private Long revieweeId;

    /**
     * 评价人角色
     * 0:学生 1：教师
     */
    @NotNull
    private Integer role;

    /**
     * 评分(1-5)
     */
    @NotNull
    private Integer rating;

    /**
     * 评价内容
     */
    private String content="该生觉得该教师不错！";

    /**
     * 是否匿名
     */
    private Boolean isAnonymous = false;

    /**
     * 回复内容
     */
    private String replyContent;

    /**
     * 回复时间
     */
    private LocalDateTime repliedAt;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

}
