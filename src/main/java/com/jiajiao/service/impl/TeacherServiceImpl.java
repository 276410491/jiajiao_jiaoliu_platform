package com.jiajiao.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.po.TeacherProfile;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.TeacherProfileVO;
import com.jiajiao.entity.vo.UserVO;
import com.jiajiao.mapper.TeacherProfileMapper;
import com.jiajiao.mapper.UserMapper;
import com.jiajiao.service.TeacherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherProfileMapper teacherProfileMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public PageResult<TeacherProfileVO> getTeacherProfile(PageQuery<TeacherProfileDTO> pageQuery) {
        PageResult<TeacherProfileVO> result = new PageResult<>();

        // 设置分页参数
        result.setPageNum(pageQuery.getPageNum());
        result.setPageSize(pageQuery.getPageSize());

        // 查询总记录数
        Long totalCount = teacherProfileMapper.countByCondition(pageQuery.getQuery());
        result.setTotal(totalCount);

        pageQuery.setOffset(pageQuery.getOffset());

        // 查询分页数据
        List<TeacherProfileVO> list = teacherProfileMapper.selectByCondition(pageQuery);
        result.setList(list);

        // 计算分页信息
        result.calculatePageInfo();

        return result;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public TeacherProfile createOrUpdateProfile(Long userId, TeacherProfileDTO teacherProfileDTO) {
        User user=userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (!user.getRole().equals(1)){
            throw new RuntimeException("只有教师才能添加资料");
        }
        // 检查是否已存在资料
        TeacherProfile existProfile=teacherProfileMapper.selectByUserId(userId);
        if (existProfile==null){
            teacherProfileDTO.setUserId(userId);
            validateAvailableTimes(teacherProfileDTO.getAvailableTimes());
            teacherProfileMapper.insert(teacherProfileDTO);
            return teacherProfileMapper.selectById(teacherProfileDTO.getTeacherId());
        }else {
            validateAvailableTimes(teacherProfileDTO.getAvailableTimes());
            teacherProfileMapper.update(teacherProfileDTO);
            return teacherProfileMapper.selectById(existProfile.getTeacherId());
        }
    }

    @Override
    public TeacherProfileVO getMyProfile(Long userId) {
        User user=userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        if (!user.getRole().equals(1)){
            throw new RuntimeException("只有教师才能获取资料");
        }
        // 检查是否已存在资料
        TeacherProfile existProfile=teacherProfileMapper.selectByUserId(userId);
        if (existProfile!=null){
            TeacherProfileVO teacherProfileVO=new TeacherProfileVO();
            BeanUtils.copyProperties(existProfile,teacherProfileVO);
            User userTemp = existProfile.getUser();
            if (userTemp != null) {
                UserVO userVO = new UserVO();
                userVO.setRealName(userTemp.getRealName());
                userVO.setEmail(userTemp.getEmail());
                userVO.setAvatarUrl(userTemp.getAvatarUrl());
                userVO.setGender(userTemp.getGender());
                userVO.setPhone(userTemp.getPhone());
                userVO.setAge(userTemp.getAge());

                teacherProfileVO.setUser(userVO);
            }
            return teacherProfileVO;
        }else {
            return null;
        }
    }

    @Override
    public void updateRating(Long teacherId, Integer newRating) {

    }

    @Override
    public void incrementCompletedOrders(Long teacherId) {

    }

    @Override
    public Integer updateTeacherProfiles(Long userId, TeacherProfileDTO teacherProfileDTO) {
        //判断管理员身份
        if (userMapper.selectById(userId).getRole()!=2) {
            throw new RuntimeException("权限不足");
        }
        return teacherProfileMapper.updateTeacherProfilesFromAdmin(teacherProfileDTO);
    }

    @Override
    public PageResult<TeacherProfileVO> getTeacherProfileFromAdmin(PageQuery<TeacherProfileDTO> pageQuery) {
        PageResult<TeacherProfileVO> result = new PageResult<>();

        // 设置分页参数
        result.setPageNum(pageQuery.getPageNum());
        result.setPageSize(pageQuery.getPageSize());

        // 查询总记录数
        Long totalCount = teacherProfileMapper.countByCondition(pageQuery.getQuery());
        result.setTotal(totalCount);

        pageQuery.setOffset(pageQuery.getOffset());

        // 查询分页数据
        List<TeacherProfileVO> list = teacherProfileMapper.selectByConditionFromAdmin(pageQuery);
        result.setList(list);

        // 计算分页信息
        result.calculatePageInfo();
        return result;
    }

    @Override
    public List<TeacherProfileVO> topTeacher() {
        return teacherProfileMapper.topTeacher();
    }

    //检查时间是否为json格式
    private void validateAvailableTimes(String availableTimes) {
        try {
            objectMapper.readTree(availableTimes);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("可授课时间格式错误");
        }
    }
    //类型转化为po
    private TeacherProfile dtoConvertToPO(TeacherProfileDTO p){
        TeacherProfile po=new TeacherProfile();
        BeanUtils.copyProperties(p,po);
        return po;
    }
}
