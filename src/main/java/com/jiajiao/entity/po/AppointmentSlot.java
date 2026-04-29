package com.jiajiao.entity.po;

import com.jiajiao.entity.dto.ScheduleInfo;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class AppointmentSlot {
    private Long appointmentId;
    private Long userId;
    private Long teacherId;
    private LocalDate startTime;
    private LocalDate endTime;
    private Integer status; // 0：未操作；1：同意；2：拒绝
    private Long orderId;
    private LocalDateTime createdAt;
    private Integer teachingMode;
    private String description;
    private String teachingAddress;

    private List<ScheduleInfo> appointmentTimes;
}
