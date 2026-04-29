package com.jiajiao.service.impl;

import com.jiajiao.entity.dto.OrderCreateDTO;
import com.jiajiao.entity.dto.ScheduleInfo;
import com.jiajiao.entity.po.AppointmentSlot;
import com.jiajiao.entity.po.Orders;
import com.jiajiao.entity.query.OrdersQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.OrdersVO;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.mapper.AppointmentSlotMapper;
import com.jiajiao.mapper.OrdersMapper;
import com.jiajiao.mapper.TeacherProfileMapper;
import com.jiajiao.mapper.UserMapper;
import com.jiajiao.service.OrdersService;
import com.jiajiao.service.TeacherService;
import com.jiajiao.service.UserBalanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@Service
public class OrdersServiceImpl implements OrdersService {

    private static final Logger log = LoggerFactory.getLogger(OrdersServiceImpl.class);

    @Autowired
    private OrdersMapper ordersMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserBalanceService userBalanceService;

    @Autowired
    private TeacherProfileMapper teacherProfileMapper;

    @Autowired
    private AppointmentSlotMapper appointmentSlotMapper;

    @Value("${order.auto-complete-days:7}")
    private Integer autoCompleteDays;

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final Random RANDOM = new Random();

    @Override
    public Integer totalOrders() {
        return ordersMapper.totalOrders();
    }

    @Override
    public Integer yesterdayNewsOrders() {
        return ordersMapper.yesterdayNewsOrders();
    }

    @Override
    public BigDecimal totalMoney() {
        return ordersMapper.totalMoney();
    }

    @Override
    public BigDecimal  yesterdayNewsMoney() {
        return ordersMapper.yesterdayNewsMoney();
    }


    @Override
    public PageResult<OrdersVO> getOrdersListFromAdmin(PageQuery<OrdersQuery> ordersQuery) {
        PageResult<OrdersVO> result=new PageResult<>();

        result.setPageNum(ordersQuery.getPageNum());
        result.setPageSize(ordersQuery.getPageSize());

        result.setTotal(ordersMapper.totalOrders().longValue());
        ordersQuery.setOffset(ordersQuery.getOffset());

        List<OrdersVO> list=ordersMapper.getOrdersListFromAdmin(ordersQuery);

        list.forEach(vo -> {
            if (vo.getScheduleInfo() != null && !vo.getScheduleInfo().isEmpty()) {
                ScheduleInfo firstSchedule = vo.getScheduleInfo().get(0);
                vo.setWeekday(firstSchedule.getWeekday());
                vo.setStartTime(firstSchedule.getStartTime());
                vo.setEndTime(firstSchedule.getEndTime());
            }
        });

        result.setList(list);
        result.calculatePageInfo();
        return result;
    }

    @Override
    public OrdersVO getOrder(OrdersQuery ordersQuery) {
        OrdersVO ordersVO = ordersMapper.getOrder(ordersQuery);

        if (ordersVO.getScheduleInfo() != null && !ordersVO.getScheduleInfo().isEmpty()) {
            ScheduleInfo firstSchedule = ordersVO.getScheduleInfo().get(0);
            ordersVO.setWeekday(firstSchedule.getWeekday());
            ordersVO.setStartTime(firstSchedule.getStartTime());
            ordersVO.setEndTime(firstSchedule.getEndTime());
        }

        return ordersVO;
    }

    @Override
    public void updateOrderStatus(Long userId,Long ordersId,Integer status) {
        if (userMapper.selectById(userId).getRole()!=2) {
            throw new RuntimeException("权限不足");
        }
        ordersMapper.updateOrderStatus(ordersId,status);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrder(Orders orders) {
        String orderNumber = generateOrderNumber();
        orders.setOrderNumber(orderNumber);
        orders.setOrderStatus(0);
        ordersMapper.insertOrder(orders);

    }

    @Override
    public void accept(Long ordersId) {
        ordersMapper.accept(ordersId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void pay(Orders orderCreateDTO) {
        OrdersQuery query=new OrdersQuery();
        query.setOrdersId(orderCreateDTO.getOrdersId());
        OrdersVO ordersVO=ordersMapper.getOrder(query);

        if (ordersVO == null) {
            throw new RuntimeException("订单不存在");
        }

        if (ordersVO.getOrderStatus() != 0 && ordersVO.getOrderStatus() != 1) {
            throw new RuntimeException("订单状态不正确，无法支付");
        }

        BigDecimal totalAmount = orderCreateDTO.getTotalAmount();
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("支付金额不正确");
        }
        ordersMapper.pay(ordersVO.getOrdersId());

        userBalanceService.freezeAmount(orderCreateDTO.getStudentId(),orderCreateDTO.getTotalAmount());

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void completeOrder(Orders orderCreateDTO) {
        OrdersQuery query = new OrdersQuery();
        query.setOrdersId(orderCreateDTO.getOrdersId());
        OrdersVO ordersVO = ordersMapper.getOrder(query);

        if (ordersVO == null) {
            throw new RuntimeException("订单不存在");
        }

        if (ordersVO.getOrderStatus() != 3) {
            throw new RuntimeException("订单状态不正确，无法完成");
        }

        ordersMapper.completeOrder(orderCreateDTO.getOrdersId());

        userBalanceService.completeOrderTransfer(orderCreateDTO.getStudentId(), orderCreateDTO.getTeacherId(), ordersVO.getTotalAmount());

        teacherProfileMapper.increaseOrder(orderCreateDTO.getTeacherId());

    }

    @Override
    public void cancel(Orders orderCreateDTO) {
        OrdersQuery query = new OrdersQuery();
        query.setOrdersId(orderCreateDTO.getOrdersId());
        OrdersVO ordersVO = ordersMapper.getOrder(query);

        if (ordersVO == null) {
            throw new RuntimeException("订单不存在");
        }

        if (ordersVO.getOrderStatus() != 3) {
            throw new RuntimeException("订单状态不正确，无法完成");
        }

        ordersMapper.cancel(orderCreateDTO.getOrdersId());

        userBalanceService.refundToStudent(orderCreateDTO.getStudentId(),ordersVO.getTotalAmount());

        ordersMapper.refund(orderCreateDTO.getOrdersId());
    }

    @Override
    public void cancel2(Orders orderCreateDTO) {
        OrdersQuery query = new OrdersQuery();
        query.setOrdersId(orderCreateDTO.getOrdersId());
        OrdersVO ordersVO = ordersMapper.getOrder(query);

        if (ordersVO == null) {
            throw new RuntimeException("订单不存在");
        }


        ordersMapper.cancel2(orderCreateDTO.getOrdersId(),orderCreateDTO.getCancellationReason());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void autoCompleteTimeoutOrders() {
        List<Orders> timeoutOrders = ordersMapper.getTimeoutOrders(autoCompleteDays);

        if (timeoutOrders == null || timeoutOrders.isEmpty()) {
            log.info("没有需要自动完成的订单");
            return;
        }

        log.info("开始处理 {} 个超时订单", timeoutOrders.size());

        for (Orders order : timeoutOrders) {
            try {
                ordersMapper.completeOrder(order.getOrdersId());

                userBalanceService.completeOrderTransfer(order.getStudentId(), order.getTeacherId(), order.getTotalAmount());

                log.info("订单 {} 已自动完成，学生ID: {}, 教师ID: {}, 金额: {}",
                        order.getOrderNumber(), order.getStudentId(), order.getTeacherId(), order.getTotalAmount());
            } catch (Exception e) {
                log.error("订单 {} 自动完成失败: {}", order.getOrderNumber(), e.getMessage(), e);
                throw new RuntimeException(e);
            }
        }

        log.info("超时订单自动完成处理完毕");
    }

    private String generateOrderNumber() {
        String randomCode = generateRandomCode(9);
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return randomCode + dateStr;
    }

    private String generateRandomCode(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        return sb.toString();
    }
}
