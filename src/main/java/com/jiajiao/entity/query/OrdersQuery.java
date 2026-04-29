package com.jiajiao.entity.query;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class OrdersQuery {
    private Long ordersId;

    /**
     * 订单号（唯一）
     */
    private String orderNumber;

    private Long studentId;

    private String studentUserName;

    private Long teacherId;

    private String teacherUserName;

    private Integer orderStatus;

}
