package com.jiajiao.entity.po;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UserBalance {
    private Long balanceId;
    
    private Long userId;
    
    private BigDecimal balance;
    
    private BigDecimal frozenBalance;
    
    private BigDecimal totalRecharge;
    
    private BigDecimal totalConsumption;
    
    private LocalDateTime updatedAt;
    
    private LocalDateTime createdAt;
}
