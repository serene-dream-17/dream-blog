-- 初始化基础权限
INSERT INTO permission (permission_no, permission_name, permission_code, resource_type, resource_path, request_method)
VALUES
-- 用户管理
('P001', '用户列表', 'user:list', 'api', '/api/user/list', 'GET'),
('P002', '用户详情', 'user:detail', 'api', '/api/user/*', 'GET'),
('P003', '创建用户', 'user:create', 'api', '/api/user', 'POST'),
('P004', '更新用户', 'user:update', 'api', '/api/user/*', 'PUT'),
('P005', '删除用户', 'user:delete', 'api', '/api/user/*', 'DELETE'),

-- 文章管理
('P006', '文章列表', 'article:list', 'api', '/api/article/list', 'GET'),
('P007', '文章详情', 'article:detail', 'api', '/api/article/*', 'GET'),
('P008', '发布文章', 'article:create', 'api', '/api/article', 'POST'),
('P009', '编辑文章', 'article:update', 'api', '/api/article/*', 'PUT'),
('P010', '删除文章', 'article:delete', 'api', '/api/article/*', 'DELETE'),

-- 分类管理
('P011', '分类列表', 'category:list', 'api', '/api/category/list', 'GET'),
('P012', '创建分类', 'category:create', 'api', '/api/category', 'POST'),
('P013', '更新分类', 'category:update', 'api', '/api/category/*', 'PUT'),
('P014', '删除分类', 'category:delete', 'api', '/api/category/*', 'DELETE'),

-- 评论管理
('P015', '评论列表', 'comment:list', 'api', '/api/comment/list', 'GET'),
('P016', '删除评论', 'comment:delete', 'api', '/api/comment/*', 'DELETE'),

-- 权限管理（仅管理员）
('P017', '角色列表', 'role:list', 'api', '/api/role/list', 'GET'),
('P018', '分配角色', 'role:assign', 'api', '/api/role/assign', 'POST');