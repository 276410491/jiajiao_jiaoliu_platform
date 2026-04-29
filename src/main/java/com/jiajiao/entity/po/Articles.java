package com.jiajiao.entity.po;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Articles {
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
    private Boolean isTop;
    private LocalDateTime publishedAt;
    private LocalDateTime updatedAt;

    // 关联信息
    private User user;
}
