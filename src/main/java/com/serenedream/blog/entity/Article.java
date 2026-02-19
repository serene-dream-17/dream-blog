package com.serenedream.blog.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/12 : 22:38
 * @Explanation: 文章对象
 */
@Data
public class Article {

    // ============== 1. 核心标识 ==============
    // 主键ID
    private Long id;
    // 文章唯一编号（对外）
    private String articleNo;
    // 作者用户编号
    private String userNo;
    // 分类ID
    private String categoryNo;

    // ============== 2. 文章内容 ==============
    // 文章标题
    private String title;
    // 文章正文
    private String content;
    // 文章摘要
    private String summary;
    // 封面图URL
    private String coverImage;

    // ============== 3. 状态与审计 ==============
    // 状态 (0:草稿, 1:已发布, 2:审核中, 3:下架)
    private Integer status;
    // 逻辑删除 (0:正常, 1:已删除)
    private Integer isDeleted;
    // 创建时间
    private LocalDateTime gmtCreate;
    // 最后修改时间
    private LocalDateTime gmtModified;
    // 发布时间
    private LocalDateTime gmtPublish;

    // ============== 4. 统计信息 ==============
    // 浏览次数
    private Integer viewCount;
    // 点赞次数
    private Integer likeCount;
    // 评论次数
    private Integer commentCount;
    // 收藏次数
    private Integer favoriteCount;

    // ============== 5. SEO ==============
    // SEO关键词（逗号分隔）
    private String keywords;
}
