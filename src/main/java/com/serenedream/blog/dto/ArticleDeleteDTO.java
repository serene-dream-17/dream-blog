package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/15 : 21:28
 * @Explanation:
 */
@Data
public class ArticleDeleteDTO {
    private String articleNo;
    private String userToken;
}
