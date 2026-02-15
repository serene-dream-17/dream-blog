package com.serenedream.blog.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:17
 * @Explanation: 文章详情 VO
 */
@Data
public class ArticleDetailVO {
    // 文章编号
    private String articleNo;
    // 标题
    private String title;
    // 正文（全文）
    private String content;
    // 摘要
    private String summary;
    // 封面图
    private String coverImage;

    // 作者信息
    // 作者编号
    private String authorNo;
    // 作者昵称
    private String authorName;
    // 作者头像
    private String authorAvatar;

    // 分类信息
    // 分类ID
    private String categoryNo;
    // 分类名称
    private String categoryName;

    // 统计数据
    // 阅读量
    private Integer viewCount;
    // 点赞数
    private Integer likeCount;
    // 评论数
    private Integer commentCount;
    // 收藏数
    private Integer favoriteCount;

    // 时间
    // 发布时间
    private LocalDateTime gmtPublish;

    // SEO
    // SEO关键词
    private String keywords;

    // 业务状态
    // 当前用户是否点赞
    private Boolean isLiked;
    // 当前用户是否收藏
    private Boolean isFavorited;
    // 是否是作者
    private Boolean isOwner;
}