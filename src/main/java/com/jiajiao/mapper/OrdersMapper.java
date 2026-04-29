package com.jiajiao.mapper;

import com.jiajiao.entity.po.Orders;
import com.jiajiao.entity.query.ArticlesQuery;
import com.jiajiao.entity.query.OrdersQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.OrdersVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface OrdersMapper {

    Integer totalOrders();

    Integer yesterdayNewsOrders();

    BigDecimal totalMoney();

    BigDecimal  yesterdayNewsMoney();

    List<OrdersVO> getOrdersListFromAdmin(@Param("query")PageQuery<OrdersQuery> articlesQuery);

    OrdersVO getOrder(@Param("query")OrdersQuery ordersQuery);

    void updateOrderStatus(@Param("query") Long ordersID, @Param("bean") Integer status);

    void insertOrder(Orders orders);

    void accept(@Param("ordersId")Long ordersId);

    void pay(@Param("ordersId")Long ordersId);

    void completeOrder(@Param("ordersId") Long ordersId);

    void cancel(@Param("ordersId") Long ordersId);

    void cancel2(@Param("ordersId") Long ordersId,@Param("cancellationReason")String cancellationReason);

    void refund(@Param("ordersId") Long ordersId);

    List<Orders> getTimeoutOrders(@Param("days") Integer days);



}
