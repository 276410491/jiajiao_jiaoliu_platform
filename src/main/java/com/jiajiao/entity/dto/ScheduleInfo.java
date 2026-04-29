package com.jiajiao.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * 课程安排信息
 */
@Data
public class ScheduleInfo {

    /**
     * 周次
     */
    private String weekday;
    
    /**
     * 开始时间
     */
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private LocalTime startTime;
    
    /**
     * 结束时间
     */
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private LocalTime endTime;

}
