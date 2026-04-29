package com.jiajiao.entity.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Data
public class ArticlesUpdateDTO {
    @NotNull(message = "文章ID不能为空")
    private Long articlesId;

    @NotNull(message = "作者ID不能为空")
    private Long authorId;

    @Size(max = 200, message = "标题长度不能超过200字符")
    private String title;

    private String coverImage;

    private String content;

    private String tags;

    private Boolean isPublished;
    private Boolean isTop;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime publishedAt;
}
