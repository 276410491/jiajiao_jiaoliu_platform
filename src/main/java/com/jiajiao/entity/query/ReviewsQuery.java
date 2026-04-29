package com.jiajiao.entity.query;

import lombok.Data;

@Data
public class ReviewsQuery {
    /**
     * 评价ID
     */
    private Long reviewsId;

    /**
     * 关联订单ID
     */
    private Long orderId;

    /**
     * 关联订单号
     */
    private String orderNumber;

    /**
     * 评价人ID
     */
    private Long reviewerId;

    //评价人用户名
    private String reviewerUserName;

    /**
     * 被评价人ID
     */
    private Long revieweeId;

    /**
     * 被评价人用户名
     */
    private String revieweeUserName;

    /**
     * 评价人身份 0学生 1教师
     */
    private Integer role;

}
