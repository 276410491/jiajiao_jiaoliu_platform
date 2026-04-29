package com.jiajiao.controller;

import com.jiajiao.entity.dto.AppointmentSlotCreateDTO;
import com.jiajiao.entity.dto.OrderCreateDTO;
import com.jiajiao.entity.dto.ScheduleInfo;
import com.jiajiao.entity.po.AppointmentSlot;
import com.jiajiao.entity.po.Orders;
import com.jiajiao.entity.query.OrdersQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.OrdersVO;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/order")
@RestController
@Validated
public class OrderController {

    @Autowired
    private OrdersService ordersService;

    @RequestMapping("/create")
    public ResultVO<OrdersVO> createOrder(@Validated @RequestBody OrderCreateDTO orderCreateDTO) {
        Orders orders=new Orders();
        orders.setStudentId(orderCreateDTO.getStudentId());
        orders.setTeacherId(orderCreateDTO.getTeacherId());
        orders.setSubject(orderCreateDTO.getSubject());
        orders.setGradeLevel(orderCreateDTO.getGradeLevel());
        orders.setTeachingMode(orderCreateDTO.getTeachingMode());
        orders.setTeachingAddress(orderCreateDTO.getTeachingAddress());
        orders.setTotalHours(orderCreateDTO.getTotalHours());
        orders.setHoursPerSession(orderCreateDTO.getHoursPerSession());
        orders.setHourlyRate(orderCreateDTO.getHourlyRate());
        orders.setTotalAmount(orderCreateDTO.getTotalAmount());
        orders.setTotalHours(orderCreateDTO.getTotalHours());
        orders.setStudentRequirements(orderCreateDTO.getStudentRequirements());
        orders.setTeacherNotes(orderCreateDTO.getTeacherNotes());
        orders.setParentContact(orderCreateDTO.getParentContact());
        orders.setStartDate(orderCreateDTO.getStartDate());
        orders.setEndDate(orderCreateDTO.getEndDate());

        ScheduleInfo scheduleInfo=new ScheduleInfo();
        scheduleInfo.setWeekday(orderCreateDTO.getWeekday());
        scheduleInfo.setStartTime(orderCreateDTO.getStartTime());
        scheduleInfo.setEndTime(orderCreateDTO.getEndTime());
        List<ScheduleInfo> list=new ArrayList<>();
        list.add(scheduleInfo);
        orders.setScheduleInfo(list);

        ordersService.createOrder(orders);

        return ResultVO.success(null);
    }

    @RequestMapping("/loadOrderList")
    public ResultVO<PageResult<OrdersVO>> loadOrderList(@RequestBody PageQuery<OrdersQuery> ordersQuery){
        return ResultVO.success(ordersService.getOrdersListFromAdmin(ordersQuery));
    }

    @RequestMapping("/getOrder")
    public ResultVO<OrdersVO> getOrder(@RequestBody OrdersQuery ordersQuery){
        return ResultVO.success(ordersService.getOrder(ordersQuery));
    }

    @RequestMapping("/accept")
    public ResultVO<OrdersVO> accept(@RequestParam Long ordersId){
        ordersService.accept(ordersId);
        return ResultVO.success(null);
    }

    @RequestMapping("/pay")
    public ResultVO<OrdersVO> pay(@Validated @RequestBody Orders orderCreateDTO){
        ordersService.pay(orderCreateDTO);
        return ResultVO.success(null);
    }

    @RequestMapping("/complete")
    public ResultVO<OrdersVO> complete(@Validated @RequestBody Orders orderCreateDTO){
        ordersService.completeOrder(orderCreateDTO);
        return ResultVO.success(null);
    }

    @RequestMapping("/refund")
    public ResultVO<OrdersVO> refund(@Validated @RequestBody Orders orderCreateDTO){
        ordersService.cancel(orderCreateDTO);
        return ResultVO.success(null);
    }

    @RequestMapping("/cancel")
    public ResultVO<OrdersVO> cancel(@Validated @RequestBody Orders orderCreateDTO){
        ordersService.cancel2(orderCreateDTO);
        return ResultVO.success(null);
    }

}

