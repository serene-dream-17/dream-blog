CREATE TABLE permission
(
    id              bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '权限ID',
    permission_no   varchar(32)  NOT NULL COMMENT '权限编号（对外）',
    permission_name varchar(100) NOT NULL COMMENT '权限名称',
    permission_code varchar(100) NOT NULL COMMENT '权限代码（user:list, article:create等）',

    -- 资源类型
    resource_type   varchar(50)  NOT NULL COMMENT '资源类型（menu, button, api）',
    resource_path   varchar(200)          DEFAULT NULL COMMENT '资源路径（API接口或前端路由）',
    request_method  varchar(10)           DEFAULT NULL COMMENT '请求方法（GET,POST,PUT,DELETE）',

    -- 层级关系
    parent_id       bigint unsigned DEFAULT NULL COMMENT '父权限ID',
    sort_order      int unsigned    NOT NULL DEFAULT '0' COMMENT '排序值',

    -- 状态与审计
    status          tinyint unsigned NOT NULL DEFAULT '1' COMMENT '状态（0:禁用,1:启用）',
    is_deleted      tinyint unsigned NOT NULL DEFAULT '0' COMMENT '逻辑删除',
    gmt_create      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    gmt_modified    datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',

    -- 索引
    PRIMARY KEY (id),
    UNIQUE KEY uk_permission_no (permission_no),
    UNIQUE KEY uk_permission_code (permission_code),
    KEY             idx_parent_id (parent_id),
    KEY             idx_resource_path (resource_path)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='权限表';

