package com.jiajiao.entity.po;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TeacherProfile {
    private Long teacherId;
    private Long userId;
    private String bio;
    private String teachingExperience;
    private String educationalBackground;
    private Integer subjectLevel; // 0:小学,1:初中,2:高中,3:大学
    private Integer majorSubjects; // 0:数学；1：语文；2：英语...
    private String availableTimes; // JSON格式{{startTime:},{endTime:}}
    private Integer hourlyRate;
    private Boolean isOnline;
    private Boolean isOffline;
    private BigDecimal rating;
    private Integer totalReviews;
    private Integer completedOrders;
    private Integer verificationStatus; // 0:未认证；1认证；2：认证中
    private Boolean isRecommended;
    private LocalDateTime createdAt;

    // 关联信息
    private User user;
}
