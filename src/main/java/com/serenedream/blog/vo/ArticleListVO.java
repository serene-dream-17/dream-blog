package com.serenedream.blog.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: Serene Dream
 * @DateTime: 2026/2/13 : 10:16
 * @Explanation: 文章列表查询 VO
 */
@Data
public class ArticleListVO {
    // 文章编号
    private String articleNo;
    // 标题
    private String title;
    // 摘要
    private String summary;
    // 封面图
    private String coverImage;

    // 作者信息
    private String userNo;
    // 作者昵称
    private String authorName;
    // 作者头像
    private String authorAvatar;

    // 分类信息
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

    // 时间
    // 发布时间
    private LocalDateTime gmtPublish;
}