package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 21:26
 * @Explanation:
 */
@Data
public class ArticlePublishDTO {
    // 文章编号
    private String title;
    private String content;
    private String summary;
    private String coverImage;
    private Long categoryId;
    private String keywords;
    private Integer status;
    private String userToken;
}
