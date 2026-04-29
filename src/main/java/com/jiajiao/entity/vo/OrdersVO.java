package com.jiajiao.entity.vo;

import com.jiajiao.entity.dto.ScheduleInfo;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class OrdersVO {
    private Long ordersId;

    private Long teacherId;

    /**
     * 订单号（唯一）
     */
    private String orderNumber;

    /**
     * 科目
     * 0:数学；1：语文；2：英语；3：物理；4：化学；5：生物；6：地理；7：历史；8：政治
     */
    private Integer subject;

    /**
     * 年级
     * 0:小学，1:初中，2:高中，3:大学
     */
    private Integer gradeLevel;

    /**
     * 授课方式
     * 0:线下 1:线上
     */
    private Integer teachingMode;

    /**
     * 授课地址 (线下)
     */
    private String teachingAddress;

    /**
     * 总课时
     */
    private Integer totalHours;

    /**
     * 每次课时
     */
    private Integer hoursPerSession;

    /**
     * 时薪
     */
    private BigDecimal hourlyRate;

    /**
     * 总金额
     */
    private BigDecimal totalAmount;

    /**
     * 订单状态
     * 0：待定 1：已接受 2：已拒绝 3：进行中 4：已完成 5：已取消 6：已退款
     */
    private Integer orderStatus;

    /**
     * 课程安排（JSON 格式）
     */
    private List<ScheduleInfo> scheduleInfo;


    /**
     * 学生特殊要求
     */
    private String studentRequirements;

    /**
     * 教师备注
     */
    private String teacherNotes;

    /**
     * 家长联系方式
     */
    private String parentContact;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 完成时间
     */
    private LocalDateTime completedAt;

    /**
     * 取消时间
     */
    private LocalDateTime cancelledAt;

    /**
     * 取消原因
     */
    private String cancellationReason;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 学生姓名（关联查询字段）
     */
    private String studentName;

    /**
     * 教师姓名（关联查询字段）
     */
    private String teacherName;


    private String weekday;
    private LocalTime startTime;
    private LocalTime endTime;
}
