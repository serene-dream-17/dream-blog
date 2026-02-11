CREATE TABLE category
(
    -- 1. 核心标识
    id            bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    category_no   varchar(32) NOT NULL COMMENT '分类唯一编号（对外）',

    -- 2. 分类信息
    category_name varchar(50) NOT NULL COMMENT '分类名称',

    -- 3. 层级结构（关键！）
    parent_id     bigint unsigned DEFAULT NULL COMMENT '父分类ID（0表示顶级分类）',
    level         tinyint unsigned NOT NULL DEFAULT '1' COMMENT '层级（1:一级,2:二级,3:三级）',
    path          varchar(500)         DEFAULT NULL COMMENT '分类路径（如 /1/10/100）',

    -- 4. 排序与展示
    sort_order    int unsigned NOT NULL DEFAULT '0' COMMENT '排序值（越小越靠前）',
    icon          varchar(200)         DEFAULT NULL COMMENT '分类图标',

    -- 5. 状态与审计
    status        tinyint unsigned NOT NULL DEFAULT '1' COMMENT '状态（0:隐藏,1:显示）',
    is_deleted    tinyint unsigned NOT NULL DEFAULT '0' COMMENT '逻辑删除',
    gmt_create    datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    gmt_modified  datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',

    -- 6. 统计（可选，用于优化）
    article_count int unsigned NOT NULL DEFAULT '0' COMMENT '文章数量',

    -- 7. 索引
    PRIMARY KEY (id),
    UNIQUE KEY uk_category_no (category_no),
    KEY           idx_parent_id (parent_id),
    KEY           idx_level (level),
    KEY           idx_sort_order (sort_order),
    KEY           idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章分类表';