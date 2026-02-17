package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:13
 * @Explanation: 编辑文件 DTO
 */
@Data
public class ArticleUpdateDTO {
    // 文章编号
    private String articleNo;
    private String title;
    private String content;
    private String summary;
    private String coverImage;
    private String categoryNo;
    private String keywords;
    private Integer status;
    private String userToken;
}