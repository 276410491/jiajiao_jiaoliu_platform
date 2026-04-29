package com.jiajiao.service.impl;

import com.jiajiao.entity.dto.ScheduleInfo;
import com.jiajiao.entity.po.Requirements;
import com.jiajiao.entity.query.OrdersQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.RequirementsQuery;
import com.jiajiao.entity.vo.OrdersVO;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.RequirementsVO;
import com.jiajiao.mapper.RequirementsMapper;
import com.jiajiao.mapper.UserMapper;
import com.jiajiao.service.RequirementsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class RequirementsServiceImpl implements RequirementsService {

    @Autowired
    private RequirementsMapper requirementsMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional
    public void createRequirement(Requirements requirements) {
        if (requirements == null) {
            throw new IllegalArgumentException("需求信息不能为空");
        }
        
        requirements.setStatus(requirements.getStatus() != null ? requirements.getStatus() : 0);
        requirements.setCreatedAt(LocalDateTime.now());
        requirements.setUpdatedAt(LocalDateTime.now());
        
        requirementsMapper.insert(requirements);
    }

    @Override
    public RequirementsVO getRequirementById(Long requirementsId) {
        if (requirementsId == null) {
            throw new IllegalArgumentException("需求 ID 不能为空");
        }
        
        RequirementsVO requirements = requirementsMapper.selectById(requirementsId);
        if (requirements == null) {
            throw new RuntimeException("需求不存在");
        }
        
        return requirements;
    }

    @Override
    public List<RequirementsVO> getRequirementsByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("用户 ID 不能为空");
        }
        List<RequirementsVO> list=requirementsMapper.selectByUserId(userId);

        list.forEach(vo -> {
            if (vo.getPreferredTimes() != null && !vo.getPreferredTimes().isEmpty()) {
                ScheduleInfo firstSchedule = vo.getPreferredTimes().get(0);
                vo.setWeekday(firstSchedule.getWeekday());
                vo.setStartTime(firstSchedule.getStartTime());
                vo.setEndTime(firstSchedule.getEndTime());
            }
        });
        
        return list;
    }

    @Override
    @Transactional
    public void updateRequirement(Requirements requirements) {
        if (requirements.getRequirementsId() == null) {
            throw new IllegalArgumentException("需求 ID 不能为空");
        }
        
        RequirementsVO existingRequirement = requirementsMapper.selectById(requirements.getRequirementsId());
        if (existingRequirement == null) {
            throw new RuntimeException("需求不存在");
        }

        requirements.setUpdatedAt(LocalDateTime.now());
        
        requirementsMapper.update(requirements);

    }

    @Override
    @Transactional
    public void deleteRequirement(Long userId,Long requirementsId) {
        if (requirementsId == null) {
            throw new IllegalArgumentException("需求 ID 不能为空");
        }
        
        RequirementsVO requirements = requirementsMapper.selectById(requirementsId);
        if (requirements == null) {
            throw new RuntimeException("需求不存在");
        }
        
        if (!userId.equals(requirements.getUserId())) {
            throw new RuntimeException("请求参数错误");
        }
        
        requirementsMapper.deleteById(requirementsId);
    }

    @Override
    public List<Requirements> getRequirementsByStatus(Integer status) {
        if (status == null) {
            throw new IllegalArgumentException("状态不能为空");
        }
        
        return requirementsMapper.selectByStatus(status);
    }

    @Override
    public Integer totalRequirements(PageQuery<RequirementsQuery> query) {
        return requirementsMapper.totalRequirements(query);
    }

    @Override
    public Integer yesterdayNewRequirements() {
        return requirementsMapper.yesterdayNewRequirements();
    }

    @Override
    public PageResult<RequirementsVO> getAllRequirements(PageQuery<RequirementsQuery> query) {
        PageResult<RequirementsVO> result=new PageResult<>();

        result.setPageNum(query.getPageNum());
        result.setPageSize(query.getPageSize());

        result.setTotal(requirementsMapper.totalRequirements(query).longValue());
        query.setOffset(query.getOffset());

        List<RequirementsVO> list=requirementsMapper.getRequirementsList(query);

        list.forEach(vo -> {
            if (vo.getPreferredTimes() != null && !vo.getPreferredTimes().isEmpty()) {
                ScheduleInfo firstSchedule = vo.getPreferredTimes().get(0);
                vo.setWeekday(firstSchedule.getWeekday());
                vo.setStartTime(firstSchedule.getStartTime());
                vo.setEndTime(firstSchedule.getEndTime());
            }
        });

        result.setList(list);
        result.calculatePageInfo();
        return result;
    }
}
