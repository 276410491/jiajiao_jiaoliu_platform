package com.jiajiao.entity.query;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ArticlesQuery {
    private Integer articlesId;
    private String title;
    private String content;
    private String coverImage;
    private Long authorId;
    private String tags;
    private Integer viewCount;
    private Integer likeCount;
    private Integer commentCount;
    private Boolean isPublished;
    private Boolean is_top;
    private LocalDateTime publishedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
