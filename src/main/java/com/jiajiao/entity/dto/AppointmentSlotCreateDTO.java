package com.jiajiao.entity.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class AppointmentSlotCreateDTO {
    private Long appointmentId;

    @NotNull(message = "学生Id不能为空")
    private Long userId;

    @NotNull(message = "教师Id不能为空")
    private Long teacherId;

    @NotNull(message = "开始时间不能为空")
    private LocalDate startTime;

    @NotNull(message = "结束时间不能为空")
    private LocalDate endTime;

    private LocalDateTime createdAt;
    private Integer teachingMode;

    @Size(max = 200, message = "备注长度不能超过 200 字符")
    private String description;

    private String teachingAddress;

    @NotNull
    private String weekday;

    @NotNull
    private LocalTime startDayTime;

    @NotNull
    private LocalTime endDayTime;

}
