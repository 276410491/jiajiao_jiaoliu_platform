package com.jiajiao.task;

import com.jiajiao.service.OrdersService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderAutoCompleteTask {

    private static final Logger log = LoggerFactory.getLogger(OrderAutoCompleteTask.class);

    @Autowired
    private OrdersService ordersService;

    @Scheduled(cron = "0 0 2 * * ?")
    public void autoCompleteTimeoutOrders() {
        log.info("========== 开始执行订单自动完成定时任务 ==========");
        try {
            ordersService.autoCompleteTimeoutOrders();
            log.info("========== 订单自动完成定时任务执行成功 ==========");
        } catch (Exception e) {
            log.error("========== 订单自动完成定时任务执行失败: {} ==========", e.getMessage(), e);
        }
    }
}
