package com.jiajiao.controller;

import com.jiajiao.entity.po.UserBalance;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.UserBalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/balance")
public class UserBalanceController {

    @Autowired
    private UserBalanceService userBalanceService;

    @RequestMapping("/recharge")
    public ResultVO<UserBalance> recharge(@RequestAttribute("userId") Long userId, BigDecimal amount){
        userBalanceService.getUserBalance(userId);
        userBalanceService.recharge(userId,amount);
        return ResultVO.success(null);
    }

    @RequestMapping("/loadBalance")
    public ResultVO<UserBalance> loadBalance(@RequestAttribute("userId") Long userId){
        return ResultVO.success(userBalanceService.getUserBalance(userId));
    }
}
