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
    public List<ArticleListVO> list(int page, int length) {
        List<ArticleListVO> list = articleMapper.list(page, length);
        return list;
    }

    @Override
    public List<ArticleListVO> queryList(int page, int length, String query) {
        List<ArticleListVO> queryList = articleMapper.selectLikeTSC(page, length, query);
        return queryList;
    }

    @Override
    public List<ArticleListVO> queryListByCategory(int page, int length, String category) {
        List<ArticleListVO> queryListByCategory = articleMapper.selectByCategory(page, length, category);
        return queryListByCategory;
    }
}
