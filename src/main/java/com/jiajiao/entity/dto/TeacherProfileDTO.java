package com.jiajiao.entity.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;


@Data
public class TeacherProfileDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long teacherId;
    private Long userId;
    private String bio;
    private String teachingExperience;
    private String educationalBackground;
    private Integer subjectLevel;
    private Integer majorSubjects;
    private String availableTimes;
    private Integer hourlyRate;
    private Boolean isOnline;
    private Boolean isOffline;
    private BigDecimal rating;
    private Integer totalReviews;
    private Integer completedOrders;
    private Integer verificationStatus;
    private Boolean isRecommended;

    private String queryContent;
}