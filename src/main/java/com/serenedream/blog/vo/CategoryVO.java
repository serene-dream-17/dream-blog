package com.serenedream.blog.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/17 : 14:25
 * @Explanation: 向前端传输的类型信息
 */
@Data
public class CategoryVO {
    // 组装树结构必须要有 ID
    private Long id;
    private String categoryNo;
    private String categoryName;
    private Long parentId;
    private Integer level;
    private String path;
    private Integer sortOrder;
    private String icon;
    private Integer articleCount;

    // 核心：增加子分类列表
    private List<CategoryVO> children;
}
