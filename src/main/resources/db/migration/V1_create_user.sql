CREATE TABLE user (
    -- 1. 核心标识
                      id bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                      user_no varchar(32) NOT NULL COMMENT '用户唯一编号(对外)',
    -- 2. 基本信息
                      `name` varchar(10) NOT NULL COMMENT '用户昵称',
                      sex varchar(1) NOT NULL DEFAULT 'U' COMMENT '性别 (M:男, F:女, U:未知)',
                      username varchar(20) NOT NULL COMMENT '用户登录账号',
                      email varchar(30) NOT NULL COMMENT '用户邮箱',
                      `password` varchar(255) NOT NULL COMMENT '加密后的密码',
                      introduction varchar(100) DEFAULT NULL COMMENT '用户简介',
                      birthday date DEFAULT NULL COMMENT '用户生日',
                      avatar_url varchar(255) DEFAULT NULL COMMENT '用户头像URL',
    -- 3. 状态与审计 (关键修正部分)
                      `status` tinyint(3) unsigned NOT NULL DEFAULT '1' COMMENT '账户状态 (0:禁用, 1:启用, 2:锁定)',
                      is_deleted tinyint(3) unsigned NOT NULL DEFAULT '0' COMMENT '逻辑删除标识 (0:正常, 1:已删除)',
                      gmt_create datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                      gmt_modified datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后修改时间',
                      last_login_time datetime DEFAULT NULL COMMENT '最后登录时间',
    -- 4. 索引 (必须补充)
                      PRIMARY KEY (id),
                      UNIQUE KEY uk_user_no (user_no),
                      UNIQUE KEY uk_username (username),
                      UNIQUE KEY uk_email (email),
                      KEY idx_status (status),
                      KEY idx_gmt_create (gmt_create)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';