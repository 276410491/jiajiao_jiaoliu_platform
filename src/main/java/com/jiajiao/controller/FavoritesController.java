package com.jiajiao.controller;

import com.jiajiao.entity.dto.FavoritesDtO;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.FavoritesVO;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.FavoritesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;


@Validated
@RestController
@RequestMapping("/favorites")
public class FavoritesController {

    @Autowired
    private FavoritesService favoritesService;

    @RequestMapping("/addFavorites")
    public ResultVO<?> addFavorites(@RequestAttribute("userId") Long userId, @RequestBody FavoritesDtO favoritesDto){
        favoritesService.addFavorites(userId,favoritesDto);
        return ResultVO.success(null);
    }

    @RequestMapping("/deleteFavorites")
    public ResultVO<?> deleteFavorites(@RequestAttribute("userId") Long userId,@NotNull Long targetId){
        System.out.println("获得的参数"+targetId);
        favoritesService.deleteFavorites(userId,targetId);
        return ResultVO.success(null);
    }

    //获取关注列表
    @RequestMapping("/getFavorites")
    public ResultVO<PageResult<FavoritesVO>> getFavorites(@RequestAttribute("userId") Long userId,@RequestBody @Validated PageQuery<FavoritesDtO> pageQuery){
        return ResultVO.success(favoritesService.getFavorites(userId,pageQuery));
    }

    @RequestMapping("/isFavorites")
    public ResultVO<?> isFavorites(@RequestAttribute("userId") Long userId,@NotNull Long targetId){
        return ResultVO.success(favoritesService.isFavorites(userId,targetId));
    }
}
