package com.jiajiao.mapper;

import com.jiajiao.entity.po.Requirements;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.RequirementsQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.RequirementsVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RequirementsMapper {

    Integer insert(@Param("bean") Requirements requirements);

    RequirementsVO selectById(@Param("requirementsId") Long requirementsId);

    List<RequirementsVO> selectByUserId(@Param("userId") Long userId);

    Integer update(@Param("bean") Requirements requirements);

    Integer deleteById(@Param("requirementsId") Long requirementsId);

    List<Requirements> selectByStatus(@Param("status") Integer status);

    Integer totalRequirements(@Param("query") PageQuery<RequirementsQuery> query);

    Integer yesterdayNewRequirements();

    List<RequirementsVO> getRequirementsList(@Param("query") PageQuery<RequirementsQuery> query);
}
