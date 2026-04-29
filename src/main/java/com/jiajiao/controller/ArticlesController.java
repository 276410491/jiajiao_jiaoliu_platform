package com.jiajiao.controller;

import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.entity.dto.ArticlesCreateDTO;
import com.jiajiao.entity.dto.ArticlesUpdateDTO;
import com.jiajiao.entity.po.Articles;
import com.jiajiao.entity.query.ArticlesQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.ArticlesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;
import java.util.List;

@Validated
@RequestMapping("/articles")
@RestController
public class ArticlesController {

    @Autowired
    private ArticlesService articlesService;

    @SkipAuth
    @RequestMapping("/getArticlesList")
    public ResultVO<PageResult<Articles>> getArticlesList(@RequestBody PageQuery<ArticlesQuery> articlesQuery){
        return ResultVO.success(articlesService.getArticlesList(articlesQuery));
    }

    @SkipAuth
    @RequestMapping("/getAllInfo")
    public ResultVO<Articles> getAllInfo(@NotNull Integer articlesId){
        return ResultVO.success(articlesService.getAllInfo(articlesId));
    }

    @RequestMapping("/addArticles")
    public ResultVO<?> addArticles(@RequestAttribute("userId") Long userId, @Validated @RequestBody ArticlesCreateDTO articlesCreateDTO){

        if (articlesService.addArticles(userId,articlesCreateDTO)>0){
            return ResultVO.success("提交成功");
        }else {
            return ResultVO.error("提交失败");
        }
    }

    @RequestMapping("/updateArticlesById")
    public ResultVO<String> updateArticlesById(@RequestAttribute("userId") Long userId,@Validated @RequestBody ArticlesUpdateDTO articlesUpdateDTO){
        if (articlesService.updateArticlesById(userId,articlesUpdateDTO)>0){
            return ResultVO.success("更新成功");
        }else {
            return ResultVO.error("更新失败");
        }
    }

    @RequestMapping("/updateViewById")
    public void updateViewById(@NotNull Integer articlesId){
        articlesService.updateViewById(articlesId);
    }

    @RequestMapping("/updateLikeById")
    public void updateLikeById(@NotNull Integer articlesId){
        articlesService.updateLikeById(articlesId);
    }

    @RequestMapping("/updateCommentById")
    public void updateCommentById(@NotNull Integer articlesId){
        articlesService.updateCommentById(articlesId);
    }

    @RequestMapping("/deleteArticles")
    public ResultVO<?> deleteArticles(@Validated @RequestBody ArticlesUpdateDTO articlesUpdateDTO){
        if (articlesService.deleteArticles(articlesUpdateDTO)>0){
            return ResultVO.success("提交成功");
        }else {
            return ResultVO.error("提交失败");
        }

    }
}






