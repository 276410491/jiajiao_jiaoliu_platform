package com.jiajiao.entity.vo;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TeacherProfileVO {
    private Long teacherId;
    private UserVO user;
    private String bio;
    private String teachingExperience;
    private String educationalBackground;
    private Integer subjectLevel;
    private Integer majorSubjects;
    private String availableTimes;
    private Integer hourlyRate;//时薪
    private Boolean isOnline;
    private Boolean isOffline;
    private BigDecimal rating;
    private Integer totalReviews;
    private Integer completedOrders;
    private Integer verificationStatus;
    private Boolean isRecommended;
}