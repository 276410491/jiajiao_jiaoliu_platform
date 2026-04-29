package com.jiajiao.service.impl;

import com.jiajiao.entity.dto.FavoritesDtO;
import com.jiajiao.entity.po.Favorites;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.FavoritesVO;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.TeacherProfileVO;
import com.jiajiao.mapper.FavoritesMapper;
import com.jiajiao.mapper.UserMapper;
import com.jiajiao.service.FavoritesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Slf4j
public class FavoritesServiceImpl implements FavoritesService {

    @Autowired
    private FavoritesMapper<Favorites,FavoritesDtO> favoritesMapper;

    @Autowired
    private UserMapper userMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addFavorites(Long userId, FavoritesDtO favoritesDto) {
        User user=userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在或用户ID不匹配");
        }
        user=userMapper.selectById(favoritesDto.getTargetId());
        if (user == null) {
            throw new RuntimeException("目标用户不存在");
        }
        Favorites favorites = new Favorites();
        favorites.setUserId(userId);
        favorites.setTargetType(user.getRole());
        favorites.setTargetId(favoritesDto.getTargetId());
        favoritesMapper.insert(favorites);
    }

    @Override
    public void deleteFavorites(Long userId, Long targetId) {
        User user=userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user=userMapper.selectById(targetId);
        if (user == null) {
            throw new RuntimeException("目标用户不存在");
        }
        favoritesMapper.delete(userId,targetId);
    }

    @Override
    public PageResult<FavoritesVO> getFavorites(Long userId, PageQuery<FavoritesDtO> pageQuery) {
        User user=userMapper.selectById(userId);
        if (user == null ) {
            throw new RuntimeException("用户不存在或用户ID不匹配");
        }
        PageResult<FavoritesVO> result = new PageResult<>();
        result.setPageNum(pageQuery.getPageNum());
        result.setPageSize(pageQuery.getPageSize());

        Long totalCount = favoritesMapper.selectAllCount(userId);
        result.setTotal(totalCount);

        pageQuery.setOffset(pageQuery.getOffset());

        List<FavoritesVO> list = favoritesMapper.selectAll(userId, pageQuery);
        result.setList(list);
        System.out.println(list);

        result.calculatePageInfo();
        return result;
    }

    @Override
    public boolean isFavorites(Long userId, Long targetId) {
        User user=userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user=userMapper.selectById(targetId);
        if (user == null) {
            throw new RuntimeException("目标用户不存在");
        }
        return favoritesMapper.isFavorites(userId, targetId);
    }
}
