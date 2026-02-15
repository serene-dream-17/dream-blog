package com.serenedream.blog.service;

import com.serenedream.blog.vo.ArticleListVO;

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
}
