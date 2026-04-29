package com.jiajiao.controller;

import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.po.TeacherProfile;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.entity.vo.TeacherProfileVO;
import com.jiajiao.entity.vo.UserVO;
import com.jiajiao.service.TeacherService;
import com.jiajiao.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/account")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private TeacherService teacherService;

    @RequestMapping("/userInfo")
    public ResultVO<UserVO> getUserInfo(@RequestAttribute("userId") Long userId) {
        UserVO userVO = userService.getUserInfo(userId);
        return ResultVO.success(userVO);
    }

    @RequestMapping("/updateInfo")
    public ResultVO<?> updateInfo(@RequestAttribute("userId") Long userId, @RequestBody User user) {
        UserVO userVO = userService.updateInfo(userId, user);
        return ResultVO.success(userVO);
    }
    //用户，根据条件得到教师资料
    @SkipAuth
    @RequestMapping("/teacherProfile")
    public ResultVO<PageResult<TeacherProfileVO>> getTeacherProfile(@RequestBody @Validated PageQuery<TeacherProfileDTO> pageQuery){
        return ResultVO.success(teacherService.getTeacherProfile(pageQuery));
    }

    @SkipAuth
    @RequestMapping("/topTeacher")
    public ResultVO<List<TeacherProfileVO>> topTeacher(){
        return ResultVO.success(teacherService.topTeacher());
    }

    //类型转换为VO
    private TeacherProfileVO poConvertToVO(TeacherProfile p) {
        TeacherProfileVO vo = new TeacherProfileVO();
        BeanUtils.copyProperties(p, vo);
        return vo;
    }
}