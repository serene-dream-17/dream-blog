CREATE TABLE article
(
    -- 1. 核心标识
    id             bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    article_no     varchar(32)  NOT NULL COMMENT '文章唯一编号（对外）',
    user_no        varchar(32)  NOT NULL COMMENT '作者用户编号',
    category_id    bigint(20) unsigned DEFAULT NULL COMMENT '分类ID',

    -- 2. 文章内容
    title          varchar(200) NOT NULL COMMENT '文章标题',
    content        longtext     NOT NULL COMMENT '文章正文',
    summary        varchar(500)          DEFAULT NULL COMMENT '文章摘要',
    cover_image    varchar(500)          DEFAULT NULL COMMENT '封面图URL',

    -- 3. 状态与审计
    status         tinyint(3) unsigned NOT NULL DEFAULT '1' COMMENT '状态 (0:草稿, 1:已发布, 2:审核中, 3:下架)',
    is_deleted     tinyint(3) unsigned NOT NULL DEFAULT '0' COMMENT '逻辑删除 (0:正常, 1:已删除)',
    gmt_create     datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    gmt_modified   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后修改时间',
    gmt_publish    datetime              DEFAULT NULL COMMENT '发布时间',

    -- 4. 统计信息（unsigned确保不为负）
    view_count     int(10) unsigned NOT NULL DEFAULT '0' COMMENT '浏览次数',
    like_count     int(10) unsigned NOT NULL DEFAULT '0' COMMENT '点赞次数',
    comment_count  int(10) unsigned NOT NULL DEFAULT '0' COMMENT '评论次数',
    favorite_count int(10) unsigned NOT NULL DEFAULT '0' COMMENT '收藏次数',

    -- 5. SEO
    keywords       varchar(200)          DEFAULT NULL COMMENT 'SEO关键词（逗号分隔）',

    -- 6. 索引（性能关键）
    PRIMARY KEY (id),
    UNIQUE KEY uk_article_no (article_no),
    KEY            idx_user_no (user_no),
    KEY            idx_category_id (category_id),
    KEY            idx_status_publish (status, gmt_publish),
    KEY            idx_gmt_create (gmt_create),
    KEY            idx_view_count (view_count) -- 热门文章排序用
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章表';