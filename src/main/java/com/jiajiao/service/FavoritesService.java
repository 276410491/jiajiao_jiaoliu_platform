package com.jiajiao.service;

import com.jiajiao.entity.dto.FavoritesDtO;
import com.jiajiao.entity.dto.TeacherProfileDTO;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.FavoritesVO;
import com.jiajiao.entity.vo.PageResult;

public interface FavoritesService {

    //关注
    public void addFavorites(Long userId, FavoritesDtO favoritesDto);

    //取关
    public void deleteFavorites(Long userId,Long targetId);

    //查询关注列表
    PageResult<FavoritesVO> getFavorites(Long userId, PageQuery<FavoritesDtO> pageQuery);

    //判断是否关注
    public boolean isFavorites(Long userId,Long targetId);
}
