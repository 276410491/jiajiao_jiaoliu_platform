package com.jiajiao.controller;

import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.entity.dto.RechargeDTO;
import com.jiajiao.entity.dto.WithdrawDTO;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.AlipayService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private AlipayService alipayService;

    /**
     * 发起充值请求
     */
    @PostMapping("/recharge")
    public ResultVO<String> recharge(@RequestAttribute("userId") Long userId, 
                                   @RequestBody RechargeDTO rechargeDTO) {
        BigDecimal amount = rechargeDTO.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return ResultVO.error("充值金额必须大于0");
        }

        String outTradeNo = generateOutTradeNo(userId);
        String payUrl = alipayService.createRechargeOrder(userId, amount, outTradeNo);
        
        return ResultVO.success(payUrl);
    }

    /**
     * 支付宝异步通知回调
     */
    @SkipAuth
    @RequestMapping(value = "/notify", method = {RequestMethod.GET, RequestMethod.POST})
    public String handleNotify(HttpServletRequest request) {
        Map<String, String[]> parameterMap = request.getParameterMap();
        
        StringBuilder sb = new StringBuilder();
        for (String key : parameterMap.keySet()) {
            String[] values = parameterMap.get(key);
            if (values != null && values.length > 0) {
                sb.append(key).append("=").append(values[0]).append("&");
            }
        }
        
        String params = sb.toString();
        if (params.endsWith("&")) {
            params = params.substring(0, params.length() - 1);
        }
        
        log.info("收到支付宝通知: {}", params);
        
        String outTradeNo = request.getParameter("out_trade_no");
        String tradeStatus = request.getParameter("trade_status");
        String totalAmount = request.getParameter("total_amount");
        
        try {
            boolean result = alipayService.handleNotify(outTradeNo, tradeStatus, totalAmount);
            return result ? "success" : "fail";
        } catch (Exception e) {
            log.error("处理支付宝通知异常", e);
            return "fail";
        }
    }

    /**
     * 提现请求
     */
    @PostMapping("/withdraw")
    public ResultVO<?> withdraw(@RequestAttribute("userId") Long userId,
                                    @RequestBody WithdrawDTO withdrawDTO) {
        BigDecimal amount = withdrawDTO.getAmount();
        String alipayAccount = withdrawDTO.getAlipayAccount();
        String alipayName = withdrawDTO.getAlipayName();
        
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return ResultVO.error("提现金额必须大于0");
        }
        
        if (alipayAccount == null || alipayAccount.trim().isEmpty()) {
            return ResultVO.error("支付宝账号不能为空");
        }
        
        if (alipayName == null || alipayName.trim().isEmpty()) {
            return ResultVO.error("收款方姓名不能为空");
        }
        
        String outBizNo = generateWithdrawNo(userId);
        boolean result = alipayService.withdrawToAlipay(userId, amount, alipayAccount, alipayName, outBizNo);
        return ResultVO.success(result);
    }

    /**
     * 生成充值交易号
     */
    private String generateOutTradeNo(Long userId) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        return "RC" + userId + "_" + timestamp;
    }

    /**
     * 生成提现交易号
     */
    private String generateWithdrawNo(Long userId) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        return "WD" + userId + "_" + timestamp;
    }
}
