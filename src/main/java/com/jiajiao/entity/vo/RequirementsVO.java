package com.jiajiao.entity.vo;

import com.jiajiao.entity.dto.ScheduleInfo;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class RequirementsVO {
    private Long requirementsId;
    private Long userId;
    private String description;
    private Integer subject;
    private Integer gradeLevel;
    private String teachingLocation;
    private List<ScheduleInfo> preferredTimes;
    private Integer teachingMode;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String studentName;
    private Integer gender;


    private String weekday;

    private LocalTime startTime;

    private LocalTime endTime;
}
