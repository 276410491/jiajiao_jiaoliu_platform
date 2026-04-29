package com.jiajiao.entity.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalTime;

@Data
public class RequirementsCreateDTO {

    private Long requirementsId;

    @NotBlank(message = "需求描述不能为空")
    private String description;
    
    @NotNull(message = "科目不能为空")
    private Integer subject;
    
    @NotNull(message = "年级不能为空")
    private Integer gradeLevel;
    
    @Size(max = 200, message = "授课地点长度不能超过 200 字符")
    private String teachingLocation;
    
    @NotNull(message = "授课方式不能为空")
    private Integer teachingMode;

    private Integer status;

    @NotNull
    private String weekday;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;
}
