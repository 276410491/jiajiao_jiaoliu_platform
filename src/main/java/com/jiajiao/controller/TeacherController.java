package com.jiajiao.controller;

import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.po.TeacherProfile;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.entity.vo.TeacherProfileVO;
import com.jiajiao.entity.vo.UserVO;
import com.jiajiao.service.TeacherService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // 教师：创建/更新教师资料
    @RequestMapping("/createOrUpdateProfile")
    public ResultVO<TeacherProfileVO> createOrUpdateProfile(@RequestAttribute Long userId, @RequestBody TeacherProfileDTO teacherProfileDTO){
        TeacherProfileVO teacherProfileVO=poConvertToVO(teacherService.createOrUpdateProfile(userId,teacherProfileDTO));
        return ResultVO.success("创建/更新成功",teacherProfileVO);
    }

    //教师,得到教师资料
    @RequestMapping("/profile")
    public ResultVO<TeacherProfileVO> getProfile(@RequestAttribute Long userId){
        TeacherProfileVO teacherProfileVO=teacherService.getMyProfile(userId);
        return ResultVO.success(teacherProfileVO);
    }


    //类型转换为VO
    private TeacherProfileVO poConvertToVO(TeacherProfile p) {
        TeacherProfileVO vo = new TeacherProfileVO();
        BeanUtils.copyProperties(p, vo);
        return vo;
    }
}
