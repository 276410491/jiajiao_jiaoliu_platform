package com.jiajiao.service.impl;

import com.jiajiao.entity.dto.ReviewsCreateDTO;
import com.jiajiao.entity.po.Orders;
import com.jiajiao.entity.po.Reviews;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.ReviewsQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ReviewsVO;
import com.jiajiao.mapper.ReviewsMapper;
import com.jiajiao.mapper.TeacherProfileMapper;
import com.jiajiao.service.ReviewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ReviewsServiceImpl implements ReviewsService {

    @Autowired
    private ReviewsMapper reviewsMapper;

    @Autowired
    private TeacherProfileMapper teacherProfileMapper;

    @Override
    public Integer totalReviews() {
        return reviewsMapper.totalReviews();
    }

    @Override
    public Integer yesterdayNewsReviews() {
        return reviewsMapper.yesterdayNewsReviews();
    }

    @Override
    public PageResult<ReviewsVO> getReviewsListFromAdmin(PageQuery<ReviewsQuery> reviewsQuery) {
        PageResult<ReviewsVO> result=new PageResult<>();

        result.setPageNum(reviewsQuery.getPageNum());
        result.setPageSize(reviewsQuery.getPageSize());

        result.setTotal(reviewsMapper.totalReviews().longValue());
        reviewsQuery.setOffset(reviewsQuery.getOffset());

        List<ReviewsVO> list=reviewsMapper.getReviewsListFromAdmin(reviewsQuery);
        result.setList(list);
        result.calculatePageInfo();
        return result;
    }

    @Override
    public Reviews getReview(ReviewsQuery reviewsQuery) {
        return reviewsMapper.getReview(reviewsQuery);
    }

    @Override
    public void delReview(ReviewsQuery reviewsQuery) {
        reviewsMapper.delReview(reviewsQuery);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createReview(ReviewsCreateDTO reviews) {
        reviewsMapper.createReview(reviews);
        
        //计算评分
        Long revieweeId = reviews.getRevieweeId();
        BigDecimal averageRating = reviewsMapper.calculateAverageRating(revieweeId);
        Integer totalReviews = reviewsMapper.countReviewsByRevieweeId(revieweeId);
        teacherProfileMapper.updateRatingAndReviews(revieweeId, averageRating, totalReviews);
    }

    @Override
    public void replyReview(Reviews reviews) {
        reviewsMapper.replyReview(reviews);
    }

    @Override
    public Boolean existsReview(Long orderId) {
        return reviewsMapper.existsReview(orderId);
    }
}
