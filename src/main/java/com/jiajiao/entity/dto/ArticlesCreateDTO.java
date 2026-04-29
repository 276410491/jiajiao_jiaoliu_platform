package com.jiajiao.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
public class ArticlesCreateDTO {
    @NotBlank(message = "标题不能为空")
    @Size(max = 200, message = "标题长度不能超过200字符")
    private String title;

    @NotBlank(message = "内容不能为空")
    private String content;

    @Size(max = 100, message = "封面图URL长度不能超过100字符")
    private String coverImage;

    @NotNull(message = "作者ID不能为空")
    private Long authorId;

    private String tags; // var 通过逗号间隔

    private LocalDateTime publishedAt;

}
