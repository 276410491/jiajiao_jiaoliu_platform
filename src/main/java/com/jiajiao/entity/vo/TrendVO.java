package com.jiajiao.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.util.regex.Pattern;

@Data
public class TrendVO {

    private LocalDate date;

    private Integer userCount;
}
