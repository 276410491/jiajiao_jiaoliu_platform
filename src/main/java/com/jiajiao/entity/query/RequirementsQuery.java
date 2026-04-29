package com.jiajiao.entity.query;

import com.jiajiao.entity.dto.ScheduleInfo;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class RequirementsQuery {
    private Long requirementsId;
    private Long userId;
    private Integer subject;
    private Integer gradeLevel;
    private String teachingLocation;
    private Integer teachingMode;
    private Integer status;
}
