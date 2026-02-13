package com.serenedream.blog.service.impl;

import com.serenedream.blog.entity.Article;
import com.serenedream.blog.mapper.ArticleMapper;
import com.serenedream.blog.service.ArticleService;
import com.serenedream.blog.vo.ArticleListVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:07
 * @Explanation: ArticleService 实现类
 */
@Service
public class ArticleServiceImpl implements ArticleService {
    @Autowired
    ArticleMapper articleMapper;

    @Override
    public List<ArticleListVO> list(String page, String length) {
        List<ArticleListVO> list = articleMapper.list(Integer.parseInt(page), Integer.parseInt(length));
        return list;
    }

    @Override
    public List<ArticleListVO> queryList(String page, String length, String query) {
        List<ArticleListVO> queryList = articleMapper.selectLikeTSC(Integer.parseInt(page), Integer.parseInt(length), query);
        return queryList;
    }

    @Override
    public List<ArticleListVO> queryListByCategory(String page, String length, String category) {
        List<ArticleListVO> queryListByCategory = articleMapper.selectByCategory(Integer.parseInt(page), Integer.parseInt(length), category);
        return queryListByCategory;
    }
}
