package com.jiajiao.entity.vo;

import com.jiajiao.entity.dto.ScheduleInfo;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class AppointmentSlotVO {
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

    private String realName;
    private String username;

    private String teacherName;

    private Integer subjectLevel;
    private Integer majorSubjects;


    private String weekday;
    private LocalTime startDayTime;
    private LocalTime endDayTime;
}
