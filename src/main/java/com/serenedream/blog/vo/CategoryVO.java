package com.serenedream.blog.vo;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/17 : 14:25
 * @Explanation: 向前端传输的类型信息
 */
public class CategoryVO {
    // ============== 1. 核心标识 ==============
    // 分类唯一编号（对外）
    private String categoryNo;

    // ============== 2. 分类信息 ==============
    // 分类名称
    private String categoryName;

    // ============== 3. 层级结构 ==============
    // 父分类ID（0表示顶级分类）
    private Long parentId;
    // 层级（1:一级,2:二级,3:三级）
    private Integer level;
    // 分类路径（如 /1/10/100）
    private String path;

    // ============== 4. 排序与展示 ==============
    // 排序值（越小越靠前）
    private Integer sortOrder;
    // 分类图标
    private String icon;

    // ============== 6. 统计信息 ==============
    // 文章数量
    private Integer articleCount;
}
