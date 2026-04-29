package com.jiajiao.service;

import com.jiajiao.entity.dto.ArticlesCreateDTO;
import com.jiajiao.entity.dto.ArticlesUpdateDTO;
import com.jiajiao.entity.po.Articles;
import com.jiajiao.entity.query.ArticlesQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ArticlesService {

    PageResult<Articles> getArticlesList(PageQuery<ArticlesQuery> articlesQuery);

    //获得基本资讯列表Admin
    PageResult<Articles> getArticlesListFromAdmin(PageQuery<ArticlesQuery> articlesQuery);


    //根据id获取目标资讯全部信息
    Articles getAllInfo(Integer articlesId);

    //发布咨询
    Integer addArticles(Long userId, ArticlesCreateDTO articlesCreateDTO);

    //多列更新，通过id
    Integer updateArticlesById(Long userId, ArticlesUpdateDTO articlesUpdateDTO);

    //更新关键信息
    void updateViewById(Integer articlesId);
    void updateLikeById(Integer articlesId);
    void updateCommentById(Integer articlesId);

    //删除资讯
    Integer deleteArticles(ArticlesUpdateDTO articlesUpdateDTO);
}
