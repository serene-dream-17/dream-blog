-- 一级分类
INSERT INTO category (category_no, category_name, parent_id, level, sort_order, status)
VALUES ('C001', '编程语言', 0, 1, 1, 1),
       ('C002', '后端开发', 0, 1, 2, 1),
       ('C003', '前端开发', 0, 1, 3, 1),
       ('C004', '数据库', 0, 1, 4, 1),
       ('C005', '运维部署', 0, 1, 5, 1),
       ('C006', '人工智能', 0, 1, 6, 1),
       ('C007', '工具资源', 0, 1, 7, 1);

-- 二级分类（编程语言）
INSERT INTO category (category_no, category_name, parent_id, level, sort_order, status)
VALUES ('C00101', 'Java', 1, 2, 1, 1),
       ('C00102', 'Python', 1, 2, 2, 1),
       ('C00103', 'JavaScript', 1, 2, 3, 1),
       ('C00104', 'Go', 1, 2, 4, 1),
       ('C00105', 'Rust', 1, 2, 5, 1);

-- 二级分类（后端开发）
INSERT INTO category (category_no, category_name, parent_id, level, sort_order, status)
VALUES ('C00201', 'Spring Boot', 2, 2, 1, 1),
       ('C00202', '微服务', 2, 2, 2, 1),
       ('C00203', '高并发', 2, 2, 3, 1),
       ('C00204', '消息队列', 2, 2, 4, 1),
       ('C00205', '分布式', 2, 2, 5, 1);

-- 二级分类（前端开发）
INSERT INTO category (category_no, category_name, parent_id, level, sort_order, status)
VALUES ('C00301', 'Vue', 3, 2, 1, 1),
       ('C00302', 'React', 3, 2, 2, 1),
       ('C00303', 'TypeScript', 3, 2, 3, 1),
       ('C00304', 'CSS/HTML', 3, 2, 4, 1),
       ('C00305', 'Uniapp', 3, 2, 5, 1);

-- 二级分类（数据库）
INSERT INTO category (category_no, category_name, parent_id, level, sort_order, status)
VALUES ('C00401', 'MySQL', 4, 2, 1, 1),
       ('C00402', 'Redis', 4, 2, 2, 1),
       ('C00403', 'MongoDB', 4, 2, 3, 1),
       ('C00404', 'Elasticsearch', 4, 2, 4, 1),
       ('C00405', 'Oracle', 4, 2, 5, 1);