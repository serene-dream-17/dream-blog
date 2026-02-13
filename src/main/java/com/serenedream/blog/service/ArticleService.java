package com.serenedream.blog.service;

import com.serenedream.blog.vo.ArticleListVO;

import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:07
 * @Explanation: 文章相关的 Service
 */
public interface ArticleService {
    List<ArticleListVO> list(String page, String length);

    List<ArticleListVO> queryList(String page, String length, String query);

    List<ArticleListVO> queryListByCategory(String page, String length, String category);
}
