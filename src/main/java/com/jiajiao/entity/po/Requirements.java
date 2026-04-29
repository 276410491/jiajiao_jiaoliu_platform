package com.jiajiao.entity.po;

import com.jiajiao.entity.dto.ScheduleInfo;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class Requirements {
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
}
