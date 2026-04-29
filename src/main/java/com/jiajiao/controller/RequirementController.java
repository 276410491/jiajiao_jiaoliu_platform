package com.jiajiao.controller;

import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.entity.dto.RequirementsCreateDTO;
import com.jiajiao.entity.dto.ScheduleInfo;
import com.jiajiao.entity.po.Requirements;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.RequirementsQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.RequirementsVO;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.RequirementsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/requirement")
@Validated
public class RequirementController {

    @Autowired
    private RequirementsService requirementsService;


    @RequestMapping("/addRequirement")
    public ResultVO<Requirements> addRequirement(@RequestAttribute("userId")Long userId, @RequestBody @Validated RequirementsCreateDTO requirementsCreateDTO){

        Requirements requirements = new Requirements();
        requirements.setUserId(userId);
        requirements.setDescription(requirementsCreateDTO.getDescription());
        requirements.setGradeLevel(requirementsCreateDTO.getGradeLevel());
        requirements.setSubject(requirementsCreateDTO.getSubject());
        requirements.setTeachingLocation(requirementsCreateDTO.getTeachingLocation());
        requirements.setTeachingMode(requirementsCreateDTO.getTeachingMode());
        ScheduleInfo scheduleInfo=new ScheduleInfo();
        scheduleInfo.setWeekday(requirementsCreateDTO.getWeekday());
        scheduleInfo.setStartTime(requirementsCreateDTO.getStartTime());
        scheduleInfo.setEndTime(requirementsCreateDTO.getEndTime());
        List<ScheduleInfo> list=new ArrayList<>();
        list.add(scheduleInfo);
        requirements.setPreferredTimes(list);

        requirementsService.createRequirement(requirements);
        return ResultVO.success(null);
    }

    @RequestMapping("/updateRequirement")
    public ResultVO<Requirements> updateRequirement(@RequestAttribute("userId")Long userId, @RequestBody RequirementsCreateDTO requirementsCreateDTO){

        Requirements requirements = new Requirements();
        requirements.setUserId(userId);
        requirements.setRequirementsId(requirementsCreateDTO.getRequirementsId());
        requirements.setDescription(requirementsCreateDTO.getDescription());
        requirements.setGradeLevel(requirementsCreateDTO.getGradeLevel());
        requirements.setSubject(requirementsCreateDTO.getSubject());
        requirements.setStatus(requirementsCreateDTO.getStatus());
        requirements.setTeachingLocation(requirementsCreateDTO.getTeachingLocation());
        requirements.setTeachingMode(requirementsCreateDTO.getTeachingMode());

        if (requirementsCreateDTO.getWeekday() != null || 
            requirementsCreateDTO.getStartTime() != null || 
            requirementsCreateDTO.getEndTime() != null) {
            ScheduleInfo scheduleInfo=new ScheduleInfo();
            scheduleInfo.setWeekday(requirementsCreateDTO.getWeekday());
            scheduleInfo.setStartTime(requirementsCreateDTO.getStartTime());
            scheduleInfo.setEndTime(requirementsCreateDTO.getEndTime());
            List<ScheduleInfo> list=new ArrayList<>();
            list.add(scheduleInfo);
            requirements.setPreferredTimes(list);
        }

        requirementsService.updateRequirement(requirements);
        return ResultVO.success(null);
    }

    @SkipAuth
    @RequestMapping("/loadRequirementList")
    public ResultVO<PageResult<RequirementsVO>> loadRequirementList(@RequestBody PageQuery<RequirementsQuery> pageQuery){
        System.out.println(pageQuery.getQuery());
        return ResultVO.success(requirementsService.getAllRequirements(pageQuery));
    }

    @RequestMapping("/loadMyRequirementList")
    public ResultVO<List<RequirementsVO>> loadMyRequirementList(@RequestAttribute("userId")Long userId){
        return ResultVO.success(requirementsService.getRequirementsByUserId(userId));
    }
    @RequestMapping("/getRequirement")
    public ResultVO<RequirementsVO> getRequirement(@RequestBody RequirementsQuery query){
        return ResultVO.success(requirementsService.getRequirementById(query.getRequirementsId()));
    }

    @RequestMapping("/delRequirement")
    public ResultVO<RequirementsVO> delRequirement(@RequestAttribute("userId") Long userId,@RequestBody RequirementsQuery query){
        requirementsService.deleteRequirement(userId,query.getRequirementsId());
        return ResultVO.success(null);
    }


}
