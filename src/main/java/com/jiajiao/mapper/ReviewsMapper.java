package com.jiajiao.mapper;

import com.jiajiao.entity.dto.ReviewsCreateDTO;
import com.jiajiao.entity.po.Reviews;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.query.ReviewsQuery;
import com.jiajiao.entity.vo.ReviewsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface ReviewsMapper {

    Integer totalReviews();

    Integer yesterdayNewsReviews();

    List<ReviewsVO> getReviewsListFromAdmin(@Param("query") PageQuery<ReviewsQuery> reviewsQuery);

    Reviews getReview(@Param("query")ReviewsQuery reviewsQuery);

    void delReview(@Param("bean")ReviewsQuery reviewsQuery);

    void createReview(@Param("bean") ReviewsCreateDTO reviews);

    void replyReview(@Param("bean") Reviews reviews);

    BigDecimal calculateAverageRating(@Param("revieweeId") Long revieweeId);

    Integer countReviewsByRevieweeId(@Param("revieweeId") Long revieweeId);

    Boolean existsReview(Long orderId);
}
