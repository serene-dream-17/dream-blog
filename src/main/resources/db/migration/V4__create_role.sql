CREATE TABLE role
(
    id           bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '角色ID',
    role_no      varchar(32) NOT NULL COMMENT '角色编号（对外）',
    role_name    varchar(50) NOT NULL COMMENT '角色名称',
    role_code    varchar(50) NOT NULL COMMENT '角色代码（ROLE_ADMIN, ROLE_USER等）',

    -- 状态与审计
    status       tinyint unsigned NOT NULL DEFAULT '1' COMMENT '状态（0:禁用,1:启用）',
    is_deleted   tinyint unsigned NOT NULL DEFAULT '0' COMMENT '逻辑删除',
    gmt_create   datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    gmt_modified datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',

    -- 索引
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_no (role_no),
    UNIQUE KEY uk_role_code (role_code),
    KEY          idx_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='角色表';

