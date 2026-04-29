package com.jiajiao.service;

import java.math.BigDecimal;

public interface AlipayService {
    
    /**
     * 创建充值订单，返回支付页面URL
     */
    String createRechargeOrder(Long userId, BigDecimal amount, String outTradeNo);
    
    /**
     * 处理支付宝异步通知
     */
    boolean handleNotify(String outTradeNo, String tradeStatus, String totalAmount);
    
    /**
     * 提现到支付宝账户
     */
    boolean withdrawToAlipay(Long userId, BigDecimal amount, String alipayAccount, String alipayName, String outBizNo);
}
