package com.jiajiao.service.impl;
import com.jiajiao.entity.dto.RegisterDTO;
import com.jiajiao.entity.dto.UserDtO;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.TeacherProfileVO;
import com.jiajiao.entity.vo.TrendVO;
import com.jiajiao.entity.vo.UserVO;
import com.jiajiao.mapper.UserMapper;
import com.jiajiao.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public User register(RegisterDTO registerDTO) {
        // 检查用户名和邮箱是否已存在
        if (userMapper.selectByUsername(registerDTO.getUsername()) != null) {
            throw new RuntimeException("用户名已存在");
        }
        if (userMapper.selectByEmail(registerDTO.getEmail()) != null) {
            throw new RuntimeException("邮箱已存在");
        }

        User user = new User();
        BeanUtils.copyProperties(registerDTO, user);
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setStatus(0);
        user.setCreatedAt(LocalDateTime.now());
        userMapper.insert(user);
        return user;
    }

    @Override
    public User login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        if (user.getStatus() == 1) {
            throw new RuntimeException("账号已被禁用");
        }

        // 更新最后登录时间
        userMapper.updateLastLogin(user.getUserId());
        return user;
    }

    @Override
    public UserVO getUserInfo(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        return userVO;
    }

    @Override
    public UserVO updateInfo(Long userId,User user){
        if (userId == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        User userQuery=userMapper.selectById(userId);
        if (userQuery==null){
            throw new RuntimeException("用户不存在");
        }
        try {
            userMapper.updateInfo(user);
            userQuery=userMapper.selectById(userId);
            UserVO userVO = new UserVO();
            BeanUtils.copyProperties(userQuery, userVO);
            return userVO;
        }catch (Exception e){
            throw new RuntimeException("更新用户信息失败");
        }
    }

    @Override
    public User selectByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public User selectByEmail(String email) {
        return userMapper.selectByEmail(email);
    }

    @Override
    public User adminLogin(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        if (!password.equals(user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        if (user.getStatus() == 1) {
            throw new RuntimeException("账号已被禁用");
        }
        if (user.getRole() != 2) {
            throw new RuntimeException("非管理员用户");
        }

        // 更新最后登录时间
        userMapper.updateLastLogin(user.getUserId());
        return user;
    }

    @Override
    public Integer totalUsers() {
        return userMapper.totalUsers();
    }

    @Override
    public Integer yesterdayNewsUsers() {
        return userMapper.yesterdayNewsUsers();
    }

    @Override
    public List<TrendVO> getTrend() {
        return userMapper.getTrend();
    }

    @Override
    public PageResult<User> getUserList(PageQuery<UserDtO> pageQuery) {
        PageResult<User> result=new PageResult<>();

        result.setPageNum(pageQuery.getPageNum());
        result.setPageSize(pageQuery.getPageSize());

        //查询总数
        result.setTotal(userMapper.totalUsers().longValue());

        //偏移量
        pageQuery.setOffset(pageQuery.getOffset());

        //查询分页数据
        List<User> list=userMapper.getUserList(pageQuery);

        result.setList(list);
        result.calculatePageInfo();
        return result;
    }

    @Override
    public Integer updateUserStatus(Long userId, UserDtO userDtO) {
        //判断管理员身份
        if (userMapper.selectById(userId).getRole()!=2) {
            throw new RuntimeException("权限不足");
        }
        return userMapper.updateUserStatus(userDtO);
    }


}