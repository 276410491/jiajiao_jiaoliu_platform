package com.jiajiao.mapper;

import com.jiajiao.entity.dto.ArticlesUpdateDTO;
import com.jiajiao.entity.dto.ArticlesCreateDTO;
import com.jiajiao.entity.po.Articles;
import com.jiajiao.entity.query.ArticlesQuery;
import com.jiajiao.entity.query.PageQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ArticlesMapper {

    //获得基本资讯列表
    List<Articles> getArticlesList(@Param("query") PageQuery<ArticlesQuery> articlesQuery);

    //根据id获取目标资讯全部信息
    Articles getAllInfo(@Param("articlesId")Integer articlesId);

    //发布咨询
    Integer addArticles(@Param("bean") ArticlesCreateDTO articlesCreateDTO);

    //多列更新，通过id
    Integer updateArticlesById(@Param("userId")Long userId,@Param("bean") ArticlesUpdateDTO articlesCreateDTO);

    //更新关键信息
    void updateViewById(@Param("articlesId")Integer articlesId);
    void updateLikeById(@Param("articlesId")Integer articlesId);
    void updateCommentById(@Param("articlesId")Integer articlesId);

    //删除资讯
    Integer deleteArticles(@Param("bean")ArticlesUpdateDTO articlesUpdateDTO);

    //获得基本资讯列表Admin
    List<Articles> getArticlesListFromAdmin(@Param("query") PageQuery<ArticlesQuery> articlesQuery);

    //查询总资讯条数
    Integer totalArticles(@Param("query") String title);
}
