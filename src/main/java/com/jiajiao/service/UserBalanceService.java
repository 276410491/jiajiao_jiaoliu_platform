package com.jiajiao.service;

import com.jiajiao.entity.po.UserBalance;

import java.math.BigDecimal;

public interface UserBalanceService {
    
    UserBalance getUserBalance(Long userId);
    
    void initUserBalance(Long userId);
    
    void recharge(Long userId, BigDecimal amount);
    
    void freezeAmount(Long userId, BigDecimal amount);
    
    void unfreezeAmount(Long userId, BigDecimal amount);

    void completeOrderTransfer(Long studentId, Long teacherId, BigDecimal amount);

    void refundToStudent(Long studentId, BigDecimal amount);

}
