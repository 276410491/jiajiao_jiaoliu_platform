package com.jiajiao.service.impl;

import com.jiajiao.entity.po.UserBalance;
import com.jiajiao.mapper.OrdersMapper;
import com.jiajiao.mapper.UserBalanceMapper;
import com.jiajiao.service.UserBalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class UserBalanceServiceImpl implements UserBalanceService {

    @Autowired
    private UserBalanceMapper userBalanceMapper;


    @Override
    public UserBalance getUserBalance(Long userId) {
        UserBalance balance = userBalanceMapper.selectByUserId(userId);
        if (balance == null) {
            initUserBalance(userId);
            balance = userBalanceMapper.selectByUserId(userId);
        }
        return balance;
    }

    @Override
    @Transactional
    public void initUserBalance(Long userId) {
        UserBalance existing = userBalanceMapper.selectByUserId(userId);
        if (existing != null) {
            return;
        }
        
        UserBalance userBalance = new UserBalance();
        userBalance.setUserId(userId);
        userBalance.setBalance(BigDecimal.ZERO);
        userBalance.setFrozenBalance(BigDecimal.ZERO);
        userBalance.setTotalRecharge(BigDecimal.ZERO);
        userBalance.setTotalConsumption(BigDecimal.ZERO);
        userBalance.setCreatedAt(LocalDateTime.now());
        userBalance.setUpdatedAt(LocalDateTime.now());
        userBalanceMapper.insert(userBalance);
    }

    @Override
    @Transactional
    //充值：增加可用余额和累计充值
    public void recharge(Long userId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("充值金额必须大于0");
        }
        int result = userBalanceMapper.increaseBalance(userId, amount);
        if (result == 0) {
            throw new RuntimeException("充值失败，用户不存在");
        }
        //TODO controller层充值模块
    }

    //冻结资金
    @Override
    @Transactional
    public void freezeAmount(Long userId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("冻结金额必须大于0");
        }
        int result = userBalanceMapper.increaseFrozenBalance(userId, amount);
        if (result == 0) {
            throw new RuntimeException("余额不足，冻结失败");
        }
    }

    //减少冻结资金
    @Override
    @Transactional
    public void unfreezeAmount(Long userId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("解冻金额必须大于0");
        }
        int result = userBalanceMapper.decreaseFrozenBalance(userId, amount);
        if (result == 0) {
            throw new RuntimeException("冻结余额不足，解冻失败");
        }
        
        userBalanceMapper.increaseBalance(userId, amount);
    }


    /**
     * 订单完成：将学生冻结余额转给教师可用余额
     * 
     * @param studentId 学生ID
     * @param teacherId 教师ID
     * @param amount 转账金额，必须大于0
     * @throws IllegalArgumentException 当转账金额小于或等于0时抛出
     * @throws RuntimeException 当学生冻结余额不足时抛出
     */
    @Override
    @Transactional
    public void completeOrderTransfer(Long studentId, Long teacherId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("转账金额必须大于0");
        }
        
        int result = userBalanceMapper.decreaseFrozenBalance(studentId, amount);
        if (result == 0) {
            throw new RuntimeException("学生冻结余额不足，转账失败");
        }
        getUserBalance(teacherId);
        userBalanceMapper.increaseBalance(teacherId, amount);
    }

    /**
     * 订单退款：解冻学生冻结余额回到可用余额
     * 
     * @param studentId 学生ID
     * @param amount 退款金额，必须大于0
     * @throws IllegalArgumentException 当退款金额小于或等于0时抛出
     * @throws RuntimeException 当学生冻结余额不足时抛出
     */
    @Override
    @Transactional
    public void refundToStudent(Long studentId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("退款金额必须大于0");
        }
        
        int result = userBalanceMapper.decreaseFrozenBalance(studentId, amount);
        if (result == 0) {
            throw new RuntimeException("冻结余额不足，退款失败");
        }
        
        userBalanceMapper.refundIncreaseBalance(studentId, amount);

    }
}
