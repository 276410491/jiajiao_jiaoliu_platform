package com.jiajiao.mapper;

import com.jiajiao.entity.dto.FavoritesDtO;
import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.po.Favorites;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.FavoritesVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FavoritesMapper<T,P> {
    Integer insert(Favorites favorites);

    List<FavoritesVO> selectAll(@Param("userId") Long userId, @Param("query") PageQuery<FavoritesDtO> pageQuery);

    Integer delete(@Param("userId") Long userId,@Param("targetId") Long targetId);

    Long selectAllCount(@Param("userId") Long userId);

    Boolean isFavorites(@Param("userId") Long userId,@Param("targetId") Long targetId);
}
