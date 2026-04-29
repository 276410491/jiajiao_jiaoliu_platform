package com.jiajiao.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class OrderCreateDTO {
    private Long ordersId;

    @NotNull
    private Long studentId;

    @NotNull
    private Long teacherId;

    @NotNull
    private Integer subject;

    @NotNull
    private Integer gradeLevel;

    @NotNull
    private Integer teachingMode;

    @NotBlank
    private String teachingAddress;

    @NotNull
    private Integer totalHours;

    @NotNull
    private Integer hoursPerSession;

    @NotNull
    private BigDecimal hourlyRate;

    @NotNull
    private BigDecimal totalAmount;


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

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;

    @NotNull
    private String weekday;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;


}
