package com.jiajiao.controller;

import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.entity.dto.LoginDTO;
import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.dto.UserDtO;
import com.jiajiao.entity.po.*;
import com.jiajiao.entity.query.ArticlesQuery;
import com.jiajiao.entity.query.OrdersQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.ReviewsQuery;
import com.jiajiao.entity.vo.*;
import com.jiajiao.service.*;
import com.jiajiao.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private ReviewsService reviewsService;

    @Autowired
    private ArticlesService articlesService;

    @Autowired
    private JwtUtil jwtUtil;


    @SkipAuth
    @RequestMapping("/login")
    public ResultVO<?> login(@RequestBody @Validated LoginDTO loginDTO){
        try {
            User user=userService.adminLogin(loginDTO.getUsername(),loginDTO.getPassword());
            Map<String, Object> data = new HashMap<>();
            data.put("userId", user.getUserId());
            data.put("username", user.getUsername());
            data.put("role", user.getRole());
            data.put("token", jwtUtil.generateToken(user.getUserId(),user.getUsername()));

            return ResultVO.success("登录成功", data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/usersCount")
    public ResultVO<Map<String,Integer>> usersCount(){
        try {
            Integer totalUsers=userService.totalUsers();
            Integer yesterdayNewsUsers=userService.yesterdayNewsUsers();
            Map<String,Integer> data=new HashMap<>();
            data.put("totalUsers",totalUsers);
            data.put("yesterdayNewsUsers",yesterdayNewsUsers);
            return ResultVO.success( data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/orderCount")
    public ResultVO<Map<String,Integer>> orderCount(){
        try {
            Integer totalOrders=ordersService.totalOrders();
            Integer yesterdayNewsOrders=ordersService.yesterdayNewsOrders();
            Map<String,Integer> data=new HashMap<>();
            data.put("totalOrders",totalOrders);
            data.put("yesterdayNewsOrders",yesterdayNewsOrders);
            return ResultVO.success( data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/moneyCount")
    public ResultVO<Map<String,BigDecimal>> moneyCount(){
        try {
            BigDecimal  totalMoney=ordersService.totalMoney();
            BigDecimal yesterdayNewsMoney=ordersService.yesterdayNewsMoney();
            Map<String,BigDecimal> data=new HashMap<>();
            data.put("totalMoney",totalMoney);
            data.put("yesterdayNewsMoney",yesterdayNewsMoney);
            return ResultVO.success( data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/reviewsCount")
    public ResultVO<Map<String,Integer>> reviewsCount(){
        try {
            Integer  totalReviews=reviewsService.totalReviews();
            Integer yesterdayNewsReviews=reviewsService.yesterdayNewsReviews();
            Map<String,Integer> data=new HashMap<>();
            data.put("totalReviews",totalReviews);
            data.put("yesterdayNewsReviews",yesterdayNewsReviews);
            return ResultVO.success( data);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @RequestMapping("/getTrend")
    public ResultVO<List<TrendVO>> getTrend(){
        return ResultVO.success(userService.getTrend());
    }

    @RequestMapping("/getUserList")
    public ResultVO<PageResult<User>> getUserList(@RequestBody PageQuery<UserDtO> pageQuery){
        return ResultVO.success(userService.getUserList(pageQuery));
    }

    @RequestMapping("/updateUserStatus")
    public ResultVO<?> updateUserStatus(@RequestAttribute("userId") Long userId, @RequestBody UserDtO userDtO){

        if(userService.updateUserStatus(userId,userDtO)>0){
            return ResultVO.success("更新成功");
        }else {
            return ResultVO.error("更新失败");
        }

    }

    @RequestMapping("/getTeacherProfilesList")
    public ResultVO<PageResult<TeacherProfileVO>> getTeacherProfilesList(@RequestBody PageQuery<TeacherProfileDTO> pageQuery){
        return ResultVO.success(teacherService.getTeacherProfileFromAdmin(pageQuery));
    }

    @RequestMapping("/updateTeacherProfiles")
    public ResultVO<?> updateTeacherProfiles(@RequestAttribute("userId") Long userId, @RequestBody TeacherProfileDTO teacherProfileDTO){
        return teacherService.updateTeacherProfiles(userId,teacherProfileDTO)>0?ResultVO.success("更新成功") : ResultVO.error("更新失败");
    }

    @RequestMapping("/getArticleList")
    public ResultVO<PageResult<Articles>> getArticleList(@RequestBody PageQuery<ArticlesQuery> articlesQuery){
        System.out.println(articlesService.getArticlesList(articlesQuery));
        return ResultVO.success(articlesService.getArticlesList(articlesQuery));
    }

    @RequestMapping("/getArticlesListFromAdmin")
    public ResultVO<PageResult<Articles>> getArticlesList(@RequestBody PageQuery<ArticlesQuery> articlesQuery){
        return ResultVO.success(articlesService.getArticlesListFromAdmin(articlesQuery));
    }

    @RequestMapping("/getOrdersListFromAdmin")
    public ResultVO<PageResult<OrdersVO>> getOrdersListFromAdmin(@RequestBody PageQuery<OrdersQuery> ordersQuery){
        return ResultVO.success(ordersService.getOrdersListFromAdmin(ordersQuery));
    }

    @RequestMapping("/getOrder")
    public ResultVO<OrdersVO> getOrder(@RequestBody OrdersQuery ordersQuery){
        return ResultVO.success(ordersService.getOrder(ordersQuery));
    }

    @RequestMapping("/updateOrderStatus")
    public ResultVO<OrdersVO> updateOrderStatus(@RequestAttribute("userId") Long userId, @RequestParam Long ordersId, @RequestParam Integer orderStatus){
        ordersService.updateOrderStatus(userId,ordersId,orderStatus);
        return ResultVO.success(null);
    }

    @RequestMapping("/getReviewsListFromAdmin")
    public ResultVO<PageResult<ReviewsVO>> getReviewsListFromAdmin(@RequestBody PageQuery<ReviewsQuery> reviewsQuery){
        return ResultVO.success(reviewsService.getReviewsListFromAdmin(reviewsQuery));
    }

    @RequestMapping("/delReview")
    public ResultVO<Reviews> delReview(@RequestBody ReviewsQuery reviewsQuery){
        reviewsService.delReview(reviewsQuery);
        return ResultVO.success(null);
    }



}
