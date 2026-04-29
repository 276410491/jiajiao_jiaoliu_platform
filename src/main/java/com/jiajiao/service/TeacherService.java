package com.jiajiao.service;

import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.po.TeacherProfile;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.TeacherProfileVO;

import java.util.List;

public interface TeacherService {

    PageResult<TeacherProfileVO> getTeacherProfile(PageQuery<TeacherProfileDTO> pageQuery);

    TeacherProfile createOrUpdateProfile(Long userId, TeacherProfileDTO teacherProfileDTO);

    TeacherProfileVO getMyProfile(Long userId);
    // 更新统计信息
    void updateRating(Long teacherId, Integer newRating);
    void incrementCompletedOrders(Long teacherId);

    Integer updateTeacherProfiles(Long userId, TeacherProfileDTO teacherProfileDTO);

    PageResult<TeacherProfileVO> getTeacherProfileFromAdmin(PageQuery<TeacherProfileDTO> pageQuery);

    List<TeacherProfileVO> topTeacher();
}
