package com.jiajiao.service.impl;

import com.jiajiao.entity.dto.ArticlesCreateDTO;
import com.jiajiao.entity.dto.ArticlesUpdateDTO;
import com.jiajiao.entity.po.Articles;
import com.jiajiao.entity.query.ArticlesQuery;
import com.jiajiao.entity.query.PageQuery;
import com.jiajiao.entity.vo.PageResult;
import com.jiajiao.mapper.ArticlesMapper;
import com.jiajiao.service.ArticlesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticlesServiceImpl implements ArticlesService {

    @Autowired
    private ArticlesMapper articlesMapper;

    @Override
    public PageResult<Articles> getArticlesList(PageQuery<ArticlesQuery> articlesQuery) {
        PageResult<Articles> result=new PageResult<>();
        // 设置分页参数
        result.setPageNum(articlesQuery.getPageNum());
        result.setPageSize(articlesQuery.getPageSize());
        //查询总数
        result.setTotal(articlesMapper.totalArticles(articlesQuery.getQuery().getTitle()).longValue());

        articlesQuery.setOffset(articlesQuery.getOffset());

        List<Articles> list=articlesMapper.getArticlesList(articlesQuery);

        result.setList(list);
        result.calculatePageInfo();
        return result;
    }

    @Override
    public PageResult<Articles> getArticlesListFromAdmin(PageQuery<ArticlesQuery> articlesQuery) {
        PageResult<Articles> result=new PageResult<>();
        // 设置分页参数
        result.setPageNum(articlesQuery.getPageNum());
        result.setPageSize(articlesQuery.getPageSize());
        //查询总数
        result.setTotal(articlesMapper.totalArticles(articlesQuery.getQuery().getTitle()).longValue());

        articlesQuery.setOffset(articlesQuery.getOffset());

        List<Articles> list=articlesMapper.getArticlesListFromAdmin(articlesQuery);
        result.setList(list);
        result.calculatePageInfo();
        return result;
    }

    @Override
    public Articles getAllInfo(Integer articlesId) {
        return articlesMapper.getAllInfo(articlesId);
    }

    @Override
    public Integer addArticles(Long userId, ArticlesCreateDTO articlesCreateDTO) {
        if (!userId.equals(articlesCreateDTO.getAuthorId())){
            throw new RuntimeException("用户不匹配！");
        }
        articlesCreateDTO.setPublishedAt(LocalDateTime.now());

        return articlesMapper.addArticles(articlesCreateDTO);
    }

    @Override
    public Integer updateArticlesById(Long userId, ArticlesUpdateDTO articlesUpdateDTO) {
        if (userId==null){
            throw new RuntimeException("请登录后再操作");
        }
        return articlesMapper.updateArticlesById(userId,articlesUpdateDTO);
    }

    @Override
    public void updateViewById(Integer articlesId) {
        articlesMapper.updateViewById(articlesId);
    }

    @Override
    public void updateLikeById(Integer articlesId) {
        articlesMapper.updateLikeById(articlesId);
    }

    @Override
    public void updateCommentById(Integer articlesId) {
        articlesMapper.updateCommentById(articlesId);
    }

    @Override
    public Integer deleteArticles(ArticlesUpdateDTO articlesUpdateDTO) {

        return articlesMapper.deleteArticles(articlesUpdateDTO);
    }
}
