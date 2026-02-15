package com.serenedream.blog.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.IdUtil;
import com.serenedream.blog.dto.ArticleDeleteDTO;
import com.serenedream.blog.dto.ArticlePublishDTO;
import com.serenedream.blog.dto.ArticleUpdateDTO;
import com.serenedream.blog.entity.Article;
import com.serenedream.blog.mapper.ArticleMapper;
import com.serenedream.blog.service.ArticleService;
import com.serenedream.blog.vo.ArticleDetailVO;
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

    @Override
    public ArticleDetailVO getDetail(String articleNo) {
        ArticleDetailVO article = articleMapper.selectById(articleNo);
        if (article == null) {
            return null;
        }
        return article;
    }

    @Override
    public int articlePublish(ArticlePublishDTO articleDTO) {
        Article article = BeanUtil.copyProperties(articleDTO, Article.class);
        article.setArticleNo(IdUtil.fastSimpleUUID());
        return articleMapper.articlePublish(article);
    }

    @Override
    public int articleUpdate(ArticleUpdateDTO articleDTO) {
        Article article = BeanUtil.copyProperties(articleDTO, Article.class);
        return articleMapper.articleUpdate(article);
    }

    @Override
    public int articleDelete(String articleNo, String authNo) {
        return articleMapper.articleDelete(articleNo, authNo);
    }

    @Override
    public Article selectByArticleNo(String articleNo) {
        return articleMapper.selectByArticleNo(articleNo);
    }
}
