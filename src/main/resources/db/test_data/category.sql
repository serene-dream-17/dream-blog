-- 一级分类
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C001', '编程语言', NULL, 1, 1, 1),
       ('C002', '后端开发', NULL, 1, 2, 1),
       ('C003', '前端开发', NULL, 1, 3, 1),
       ('C004', '数据库', NULL, 1, 4, 1),
       ('C005', '运维部署', NULL, 1, 5, 1),
       ('C006', '人工智能', NULL, 1, 6, 1),
       ('C007', '工具资源', NULL, 1, 7, 1);

-- 二级分类（编程语言）- parent_no 使用 C001
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00101', 'Java', 'C001', 2, 1, 1),
       ('C00102', 'Python', 'C001', 2, 2, 1),
       ('C00103', 'JavaScript', 'C001', 2, 3, 1),
       ('C00104', 'Go', 'C001', 2, 4, 1),
       ('C00105', 'Rust', 'C001', 2, 5, 1);

-- 二级分类（后端开发）- parent_no 使用 C002
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00201', 'Spring Boot', 'C002', 2, 1, 1),
       ('C00202', '微服务', 'C002', 2, 2, 1),
       ('C00203', '高并发', 'C002', 2, 3, 1),
       ('C00204', '消息队列', 'C002', 2, 4, 1),
       ('C00205', '分布式', 'C002', 2, 5, 1);

-- 二级分类（前端开发）- parent_no 使用 C003
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00301', 'Vue', 'C003', 2, 1, 1),
       ('C00302', 'React', 'C003', 2, 2, 1),
       ('C00303', 'TypeScript', 'C003', 2, 3, 1),
       ('C00304', 'CSS/HTML', 'C003', 2, 4, 1),
       ('C00305', 'Uniapp', 'C003', 2, 5, 1);

-- 二级分类（数据库）- parent_no 使用 C004
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00401', 'MySQL', 'C004', 2, 1, 1),
       ('C00402', 'Redis', 'C004', 2, 2, 1),
       ('C00403', 'MongoDB', 'C004', 2, 3, 1),
       ('C00404', 'Elasticsearch', 'C004', 2, 4, 1),
       ('C00405', 'Oracle', 'C004', 2, 5, 1);

-- 可以继续添加其他二级分类（运维部署、人工智能、工具资源）
-- 运维部署
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00501', 'Docker', 'C005', 2, 1, 1),
       ('C00502', 'Kubernetes', 'C005', 2, 2, 1),
       ('C00503', 'Jenkins', 'C005', 2, 3, 1),
       ('C00504', 'Linux', 'C005', 2, 4, 1),
       ('C00505', 'Nginx', 'C005', 2, 5, 1);

-- 人工智能
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00601', '机器学习', 'C006', 2, 1, 1),
       ('C00602', '深度学习', 'C006', 2, 2, 1),
       ('C00603', 'NLP', 'C006', 2, 3, 1),
       ('C00604', '计算机视觉', 'C006', 2, 4, 1),
       ('C00605', 'AI框架', 'C006', 2, 5, 1);

-- 工具资源
INSERT INTO category (category_no, category_name, parent_no, level, sort_order, status)
VALUES ('C00701', 'Git', 'C007', 2, 1, 1),
       ('C00702', 'IDE', 'C007', 2, 2, 1),
       ('C00703', '调试工具', 'C007', 2, 3, 1),
       ('C00704', '性能工具', 'C007', 2, 4, 1),
       ('C00705', '协作工具', 'C007', 2, 5, 1);