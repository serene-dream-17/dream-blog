package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:11
 * @Explanation: 发布文章DTO
 */
@Data
public class ArticleCreateDTO {
    // 标题
    private String title;
    // 正文
    private String content;
    // 摘要
    private String summary;
    // 封面图
    private String coverImage;
    // 分类ID
    private String categoryNo;
    // SEO关键词
    private String keywords;
    // 0:草稿, 1:发布
    private Integer status;
}