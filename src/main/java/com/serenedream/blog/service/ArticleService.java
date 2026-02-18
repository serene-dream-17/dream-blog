package com.serenedream.blog.service;

import com.serenedream.blog.common.Result;
import com.serenedream.blog.dto.ArticleDeleteDTO;
import com.serenedream.blog.dto.ArticlePublishDTO;
import com.serenedream.blog.dto.ArticleUpdateDTO;
import com.serenedream.blog.entity.Article;
import com.serenedream.blog.vo.ArticleDetailVO;
import com.serenedream.blog.vo.ArticleListVO;
import com.serenedream.blog.vo.PageListVO;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:07
 * @Explanation: 文章相关的 Service
 */
public interface ArticleService {
    List<ArticleListVO> list(int page, int length);

    List<ArticleListVO> queryList(int page, int length, String query);

    List<ArticleListVO> queryListByCategory(int page, int length, String category);

    ArticleDetailVO getDetail(String articleNo);

    int articlePublish(ArticlePublishDTO articleDTO);

    int articleUpdate(ArticleUpdateDTO articleDTO);

    int articleDelete(String articleNo, String authNo);

    Article selectByArticleNo(String articleNo);

    List<ArticleListVO> selectByUserNo(int page, int length, String userNoByToken);
}
