package com.serenedream.blog.dto;

import lombok.Data;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:14
 * @Explanation: 文章列表查询参数 DTO
 */
@Data
public class ArticleQueryDTO {

    // 页码，默认第1页
    private Integer page = 1;
    // 每页条数，默认10条
    private Integer size = 10;
    // 分类ID（筛选）
    private String categoryNo;
    // 搜索关键词
    private String keyword;
    // 排序字段
    private String sortBy = "gmt_publish";
    // 排序方向
    private String sortOrder = "desc";
}