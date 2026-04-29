package com.jiajiao.service;

import com.jiajiao.entity.dto.RegisterDTO;
import com.jiajiao.entity.dto.UserDtO;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.TeacherProfileVO;
import com.jiajiao.entity.vo.TrendVO;
import com.jiajiao.entity.vo.UserVO;

import java.util.List;

public interface UserService {

    User register(RegisterDTO registerDTO);

    User login(String username, String password);

    UserVO getUserInfo(Long userId);

    UserVO updateInfo(Long userId,User user);

    User selectByUsername(String username);

    User selectByEmail(String email);

    User adminLogin(String username, String password);

    Integer totalUsers();

    Integer yesterdayNewsUsers();

    List<TrendVO> getTrend();

    PageResult<User> getUserList(PageQuery<UserDtO> pageQuery);

    Integer updateUserStatus(Long userId,UserDtO userDtO);

}