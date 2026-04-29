package com.jiajiao.mapper;
import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.po.TeacherProfile;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.TeacherProfileVO;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface TeacherProfileMapper {


    Integer insert(@Param("bean") TeacherProfileDTO profile);

    TeacherProfile selectById(@Param("teacherId") Long teacherId);

    TeacherProfile selectByUserId(@Param("userId") Long userId);
    //多条件查询
    List<TeacherProfileVO> selectByCondition(@Param("query") PageQuery<TeacherProfileDTO> pageQuery);
    // 查询总数
    Long countByCondition(@Param("dto") TeacherProfileDTO teacherProfileDTO);

    Integer update(@Param("bean") TeacherProfileDTO profile);
    //更新，管理员
    Integer updateTeacherProfilesFromAdmin(@Param("bean") TeacherProfileDTO profile);
    //多条件查询,管理员
    List<TeacherProfileVO> selectByConditionFromAdmin(@Param("query") PageQuery<TeacherProfileDTO> pageQuery);

    void increaseOrder(@Param("userId")Long userId);

    void updateRatingAndReviews(@Param("userId") Long userId, @Param("rating") java.math.BigDecimal rating, @Param("totalReviews") Integer totalReviews);

    List<TeacherProfileVO> topTeacher();
}