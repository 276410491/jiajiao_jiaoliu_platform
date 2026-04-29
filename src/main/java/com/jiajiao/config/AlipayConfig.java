package com.jiajiao.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "alipay")
public class AlipayConfig {
    
    private String appId;
    private String privateKey;
    private String publicKey;
    private String alipayPublicKey; // 添加支付宝公钥
    private String gatewayUrl;
    private String charset;
    private String format;
    private String signType;
    
    // 回调地址
    private String notifyUrl="http://a7ca96b9.natappfree.cc/api/payment/notify";
    private String returnUrl="http://localhost:5173/PersonalCenter/balance";
}
