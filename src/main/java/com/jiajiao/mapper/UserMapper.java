package com.jiajiao.mapper;
import com.jiajiao.entity.dto.UserDtO;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.TrendVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    Integer insert(@Param("bean")User user);

    User selectById(@Param("userId")Long userId);

    User selectByUsername(@Param("username")String username);

    User selectByEmail(@Param("email")String email);

    //UPDATE users SET last_login_at = NOW() WHERE user_id = #{userId}
    Integer updateLastLogin(@Param("userId")Long userId);

    Integer updateInfo(@Param("bean")User user);

    //根据userId与图片名删除头像
    Integer deleteAvatarByUserId(@Param("userId")Long userId);

    // 扩展方法：统计用户数量
    Integer totalUsers();
    //统计昨日0点到当前时间新增用户数量
    Integer yesterdayNewsUsers();

    List<TrendVO> getTrend();

    List<User> getUserList(@Param("query") PageQuery<UserDtO> pageQuery);

    Integer updateUserStatus(@Param("bean") UserDtO userDtO);
}