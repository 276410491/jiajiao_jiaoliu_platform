package com.jiajiao.service;

import com.jiajiao.entity.po.Requirements;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.RequirementsQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.RequirementsVO;

import java.util.List;

public interface RequirementsService {

    void createRequirement(Requirements requirements);

    RequirementsVO getRequirementById(Long requirementsId);

    List<RequirementsVO> getRequirementsByUserId(Long userId);

    void updateRequirement( Requirements requirements);

    void deleteRequirement(Long userId,Long requirementsId);

    List<Requirements> getRequirementsByStatus(Integer status);

    Integer totalRequirements(PageQuery<RequirementsQuery> query);

    Integer yesterdayNewRequirements();

    PageResult<RequirementsVO> getAllRequirements(PageQuery<RequirementsQuery> query);
}
