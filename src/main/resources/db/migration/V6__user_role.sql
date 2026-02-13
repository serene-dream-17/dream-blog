CREATE TABLE user_role
(
    id           bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    user_no      varchar(32) NOT NULL COMMENT '用户编号',
    role_no      varchar(32) NOT NULL COMMENT '角色编号',

    -- 审计字段
    gmt_create   datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    gmt_modified datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',

    -- 索引
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_role (user_no, role_no),
    KEY          idx_user_no (user_no),
    KEY          idx_role_no (role_no)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='用户角色关联表';

-- 初始化：默认所有用户都是普通用户（在注册时自动添加）