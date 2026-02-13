CREATE TABLE role_permission
(
    id            bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    role_no       varchar(32) NOT NULL COMMENT '角色编号',
    permission_no varchar(32) NOT NULL COMMENT '权限编号',

    -- 审计字段
    gmt_create    datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    gmt_modified  datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',

    -- 索引
    PRIMARY KEY (id),
    UNIQUE KEY uk_role_permission (role_no, permission_no),
    KEY           idx_role_no (role_no),
    KEY           idx_permission_no (permission_no)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='角色权限关联表';

-- 初始化：给不同角色分配权限
INSERT INTO role_permission (role_no, permission_no)
VALUES
-- 超级管理员：所有权限
('R001', 'P001'),
('R001', 'P002'),
('R001', 'P003'),
('R001', 'P004'),
('R001', 'P005'),
('R001', 'P006'),
('R001', 'P007'),
('R001', 'P008'),
('R001', 'P009'),
('R001', 'P010'),
('R001', 'P011'),
('R001', 'P012'),
('R001', 'P013'),
('R001', 'P014'),
('R001', 'P015'),
('R001', 'P016'),
('R001', 'P017'),
('R001', 'P018'),

-- 管理员：除用户管理外的所有权限
('R002', 'P006'),
('R002', 'P007'),
('R002', 'P008'),
('R002', 'P009'),
('R002', 'P010'),
('R002', 'P011'),
('R002', 'P012'),
('R002', 'P013'),
('R002', 'P014'),
('R002', 'P015'),
('R002', 'P016'),

-- 普通用户：基础查询权限
('R003', 'P006'),
('R003', 'P007'),
('R003', 'P011'),
('R003', 'P015'),
('R003', 'P008'),
('R003', 'P009'), -- 自己的文章可增删改

-- 游客：仅查看权限
('R004', 'P006'),
('R004', 'P007'),
('R004', 'P011');