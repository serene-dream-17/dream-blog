CREATE TABLE operation_log
(
    id              bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    log_no          varchar(32)  NOT NULL COMMENT '日志编号',
    user_no         varchar(32)           DEFAULT NULL COMMENT '操作用户编号',
    username        varchar(50)           DEFAULT NULL COMMENT '操作用户名',

    -- 操作信息
    operation_type  varchar(50)  NOT NULL COMMENT '操作类型（CREATE, UPDATE, DELETE, QUERY）',
    operation_desc  varchar(500) NOT NULL COMMENT '操作描述',
    request_url     varchar(200) NOT NULL COMMENT '请求URL',
    request_method  varchar(10)  NOT NULL COMMENT '请求方法',
    request_params  text                  DEFAULT NULL COMMENT '请求参数',
    response_result text                  DEFAULT NULL COMMENT '响应结果',

    -- 客户端信息
    ip_address      varchar(50)           DEFAULT NULL COMMENT 'IP地址',
    user_agent      varchar(500)          DEFAULT NULL COMMENT '浏览器标识',

    -- 执行信息
    execution_time  int unsigned    DEFAULT NULL COMMENT '执行耗时（毫秒）',
    is_success      tinyint(1)      NOT NULL DEFAULT '1' COMMENT '是否成功（0:失败,1:成功）',

    -- 审计字段
    gmt_create      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',

    -- 索引
    PRIMARY KEY (id),
    UNIQUE KEY uk_log_no (log_no),
    KEY             idx_user_no (user_no),
    KEY             idx_operation_type (operation_type),
    KEY             idx_gmt_create (gmt_create),
    KEY             idx_ip_address (ip_address)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='操作日志表';