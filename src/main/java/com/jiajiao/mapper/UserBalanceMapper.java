package com.jiajiao.mapper;

import com.jiajiao.entity.po.UserBalance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface UserBalanceMapper {
    
    UserBalance selectByUserId(@Param("userId") Long userId);
    
    int insert(UserBalance userBalance);

    //更新：更新用户余额信息
    int updateBalance(UserBalance userBalance);

    //增减可用余额：原子操作增加或减少可用余额
    int increaseBalance(@Param("userId") Long userId, @Param("amount") BigDecimal amount);

    void refundIncreaseBalance(@Param("userId") Long userId, @Param("amount") BigDecimal amount);
    
    int decreaseBalance(@Param("userId") Long userId, @Param("amount") BigDecimal amount);

    //增减冻结余额
    int increaseFrozenBalance(@Param("userId") Long userId, @Param("amount") BigDecimal amount);
    
    int decreaseFrozenBalance(@Param("userId") Long userId, @Param("amount") BigDecimal amount);

    void withdrawal(@Param("userId") Long userId, @Param("amount") BigDecimal amount);
}
