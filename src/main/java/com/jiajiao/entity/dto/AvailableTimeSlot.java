package com.jiajiao.entity.dto;

import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class AvailableTimeSlot {
    private Integer weekday; // 0-6 表示周日到周六
    private List<TimeRange> timeRanges;

    @Data
    public static class TimeRange {
        private LocalTime startTime;
        private LocalTime endTime;
    }
}