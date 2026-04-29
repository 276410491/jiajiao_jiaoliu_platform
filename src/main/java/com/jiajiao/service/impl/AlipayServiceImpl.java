package com.jiajiao.service.impl;

import com.alibaba.fastjson.JSON;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayFundTransUniTransferRequest;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;
import com.alipay.api.response.AlipayTradePagePayResponse;
import com.jiajiao.config.AlipayConfig;
import com.jiajiao.mapper.UserBalanceMapper;
import com.jiajiao.service.AlipayService;
import com.jiajiao.service.UserBalanceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class AlipayServiceImpl implements AlipayService {

    @Autowired
    private AlipayConfig alipayConfig;

    @Autowired
    private UserBalanceService userBalanceService;

    @Autowired
    private UserBalanceMapper userBalanceMapper;

    private AlipayClient getAlipayClient() {
        return new DefaultAlipayClient(
                alipayConfig.getGatewayUrl(),
                alipayConfig.getAppId(),
                alipayConfig.getPrivateKey(),
                alipayConfig.getFormat(),
                alipayConfig.getCharset(),
                alipayConfig.getAlipayPublicKey(),
                alipayConfig.getSignType()

        );
    }

    @Override
    public String createRechargeOrder(Long userId, BigDecimal amount, String outTradeNo) {
        try {
            AlipayClient client = getAlipayClient();
            
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setNotifyUrl(alipayConfig.getNotifyUrl());
            request.setReturnUrl(alipayConfig.getReturnUrl());
            
            Map<String, Object> bizContent = new HashMap<>();
            bizContent.put("out_trade_no", outTradeNo);
            bizContent.put("total_amount", amount.toString());
            bizContent.put("subject", "家教平台充值");
            bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");
            
            request.setBizContent(JSON.toJSONString(bizContent));
            
            AlipayTradePagePayResponse response = client.pageExecute(request);
            
            if (response.isSuccess()) {
                log.info("创建充值订单成功，交易号: {}, 用户: {}, 金额: {}", outTradeNo, userId, amount);
                return response.getBody();
            } else {
                log.error("创建充值订单失败: {}", response.getMsg());
                throw new RuntimeException("创建充值订单失败: " + response.getMsg());
            }
        } catch (AlipayApiException e) {
            log.error("调用支付宝接口异常", e);
            throw new RuntimeException("调用支付宝接口异常: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public boolean handleNotify(String outTradeNo, String tradeStatus, String totalAmount) {
        if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
            log.info("收到支付宝充值成功通知，交易号: {}, 金额: {}", outTradeNo, totalAmount);
            
            try {
                Long userId = extractUserIdFromOutTradeNo(outTradeNo);
                BigDecimal amount = new BigDecimal(totalAmount);
                
                userBalanceService.recharge(userId, amount);
                
                log.info("用户 {} 充值成功，金额: {}", userId, amount);
                return true;
            } catch (Exception e) {
                log.error("处理充值通知失败，交易号: {}", outTradeNo, e);
                return false;
            }
        }
        
        log.warn("无效的支付状态: {}", tradeStatus);
        return false;
    }

    @Override
    @Transactional
    public boolean withdrawToAlipay(Long userId, BigDecimal amount, String alipayAccount, String alipayName, String outBizNo) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("提现金额必须大于0");
        }

        try {
            AlipayClient client = getAlipayClient();
            
            AlipayFundTransUniTransferRequest request = new AlipayFundTransUniTransferRequest();
            
            Map<String, Object> bizContent = new HashMap<>();
            bizContent.put("out_biz_no", outBizNo);
            bizContent.put("trans_amount", amount.toString());
            bizContent.put("product_code", "TRANS_ACCOUNT_NO_PWD");
            bizContent.put("biz_scene", "DIRECT_TRANSFER");
            
            Map<String, String> participant = new HashMap<>();
            participant.put("identity_type", "ALIPAY_LOGON_ID");
            participant.put("identity", alipayAccount);
            participant.put("name", alipayName);
            bizContent.put("payee_info", participant);
            
            request.setBizContent(JSON.toJSONString(bizContent));
            
            AlipayFundTransUniTransferResponse response = client.execute(request);
            
            if (response.isSuccess()) {

                //todo  该方法会增加消费记录
                userBalanceMapper.withdrawal(userId, amount);
                
                log.info("用户 {} 提现成功，提现单号: {}, 金额: {}, 支付宝账号: {}, 姓名: {}", 
                        userId, outBizNo, amount, alipayAccount, alipayName);
                return true;
            } else {
                log.error("提现失败: {}", response.getMsg());
                throw new RuntimeException("提现失败: " + response.getMsg());
            }
        } catch (AlipayApiException e) {
            log.error("调用支付宝提现接口异常", e);
            throw new RuntimeException("调用支付宝提现接口异常: " + e.getMessage());
        }
    }

    /**
     * 从交易号中提取用户ID
     * 交易号格式: RC{userId}_{timestamp} 或 WD{userId}_{timestamp}
     */
    private Long extractUserIdFromOutTradeNo(String outTradeNo) {
        if (outTradeNo == null || outTradeNo.length() < 3) {
            throw new IllegalArgumentException("无效的交易号");
        }
        
        String userIdStr = outTradeNo.substring(2, outTradeNo.indexOf("_"));
        return Long.parseLong(userIdStr);
    }
}
