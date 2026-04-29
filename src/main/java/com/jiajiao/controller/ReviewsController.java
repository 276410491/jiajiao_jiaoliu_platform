package com.jiajiao.controller;

import com.jiajiao.entity.dto.ReviewsCreateDTO;
import com.jiajiao.entity.po.Reviews;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.ReviewsQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.entity.vo.ReviewsVO;
import com.jiajiao.service.ReviewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;

@Validated
@RestController
@RequestMapping("/review")
public class ReviewsController {

    @Autowired
    private ReviewsService reviewsService;

    @RequestMapping("/create")
    public ResultVO<ReviewsVO> createReview(@Validated @RequestBody ReviewsCreateDTO reviews){
        reviewsService.createReview(reviews);
        return ResultVO.success(null);
    }

    @RequestMapping("/exists")
    public ResultVO<Boolean> existsReview(@RequestParam @NotNull Long orderId){
        return ResultVO.success(reviewsService.existsReview(orderId));
    }

    @RequestMapping("/reply")
    public ResultVO<ReviewsVO> replyReview(@RequestBody Reviews reviews){
        //id 与回复内容
        reviewsService.replyReview(reviews);
        return ResultVO.success(null);
    }

    @RequestMapping("/load")
    public ResultVO<PageResult<ReviewsVO>> loadReview(@RequestBody PageQuery<ReviewsQuery> reviewsQuery){
        //id
        return ResultVO.success(reviewsService.getReviewsListFromAdmin(reviewsQuery));
    }

    @RequestMapping("/del")
    public ResultVO<ReviewsVO> delReview(@RequestBody ReviewsQuery reviews){
        //id
        reviewsService.delReview(reviews);
        return ResultVO.success(null);
    }

    @RequestMapping("/getReview")
    public ResultVO<Reviews> getReview(@RequestBody ReviewsQuery reviews){

        return ResultVO.success(reviewsService.getReview(reviews));
    }
}
