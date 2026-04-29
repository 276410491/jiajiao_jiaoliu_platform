package com.jiajiao.service;

import com.jiajiao.entity.dto.ReviewsCreateDTO;
import com.jiajiao.entity.po.Reviews;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.ReviewsQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ReviewsVO;

import java.util.List;

public interface ReviewsService {

    Integer totalReviews();

    Integer yesterdayNewsReviews();

    PageResult<ReviewsVO> getReviewsListFromAdmin(PageQuery<ReviewsQuery> reviewsQuery);

    Reviews getReview(ReviewsQuery reviewsQuery);

    void delReview(ReviewsQuery reviewsQuery);

    void createReview(ReviewsCreateDTO reviews);

    void replyReview(Reviews reviews);

    Boolean existsReview(Long orderId);

}
