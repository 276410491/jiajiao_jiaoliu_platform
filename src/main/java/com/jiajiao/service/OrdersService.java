package com.jiajiao.service;

import com.jiajiao.entity.dto.OrderCreateDTO;
import com.jiajiao.entity.po.Orders;
import com.jiajiao.entity.query.OrdersQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.OrdersVO;
import com.jiajiao.entity.vo.PageResult;

import java.math.BigDecimal;

public interface OrdersService {


    Integer totalOrders();

    Integer yesterdayNewsOrders();

    BigDecimal totalMoney();

    BigDecimal  yesterdayNewsMoney();

    PageResult<OrdersVO> getOrdersListFromAdmin(PageQuery<OrdersQuery> ordersQuery);

    OrdersVO getOrder(OrdersQuery ordersQuery);

    void updateOrderStatus(Long userId,Long ordersId,Integer status);

    void createOrder(Orders orders);

    void accept(Long ordersId);

    void pay(Orders orderCreateDTO);

    void completeOrder(Orders orderCreateDTO);

    void cancel(Orders orderCreateDTO);

    void cancel2(Orders orderCreateDTO);

    void autoCompleteTimeoutOrders();
}
