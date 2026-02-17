INSERT INTO article (article_no, user_no, category_no, title, content, summary, status, is_deleted, gmt_create,
                     gmt_modified, gmt_publish, view_count, like_count, comment_count, favorite_count, keywords)
VALUES
-- Java/Spring相关文章 -> C002 (后端开发)
('A2024000001', 'U20240001', 'C002', 'Java 21 新特性详解：虚拟线程实战', '虚拟线程是Java 21最重要的特性...',
 '一文读懂Java 21虚拟线程的使用场景和最佳实践', 1, 0, NOW() - INTERVAL 30 DAY, NOW() - INTERVAL 30 DAY,
 NOW() - INTERVAL 30 DAY, 1250, 89, 23, 45, 'Java21,虚拟线程,协程,并发编程'),

('A2024000002', 'U20240001', 'C002', 'Spring Boot 3.2 性能调优指南', '从JVM参数到数据库连接池...',
 '让你的Spring Boot应用飞起来', 1, 0, NOW() - INTERVAL 28 DAY, NOW() - INTERVAL 28 DAY, NOW() - INTERVAL 28 DAY,
 890, 67, 15, 32, 'SpringBoot,性能优化,JVM,调优'),

('A2024000003', 'U20240003', 'C002', 'Java内存模型深度解析', '从CPU缓存一致性到JMM...', '彻底理解Java内存模型', 1, 0,
 NOW() - INTERVAL 25 DAY, NOW() - INTERVAL 25 DAY, NOW() - INTERVAL 25 DAY, 2340, 156, 34, 78,
 'JMM,Java内存模型,并发,volatile'),

-- 微服务/分布式相关 -> C002 (后端开发)
('A2024000004', 'U20240005', 'C002', '微服务架构下的分布式事务解决方案', 'Seata、TX-LCN、最终一致性...',
 '5种分布式事务方案对比', 1, 0, NOW() - INTERVAL 22 DAY, NOW() - INTERVAL 22 DAY, NOW() - INTERVAL 22 DAY, 1870,
 123, 28, 56, '分布式事务,Seata,TCC,最终一致性'),

('A2024000012', 'U20240011', 'C002', 'Spring Cloud Alibaba 实战', 'Nacos、Sentinel、Seata...', '微服务全家桶实战指南',
 1, 0, NOW() - INTERVAL 12 DAY, NOW() - INTERVAL 12 DAY, NOW() - INTERVAL 12 DAY, 1670, 112, 28, 54,
 'SpringCloud,Alibaba,Nacos,Sentinel'),

('A2024000020', 'U20240019', 'C002', '高并发系统设计40问', '缓存、异步、池化、限流...', '大厂高并发面试题解析', 1, 0,
 NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 4 DAY, 3450, 234, 56, 123,
 '高并发,性能优化,系统设计'),

-- Python相关文章 -> C001 (编程语言)
('A2024000006', 'U20240004', 'C001', 'Python 3.12 新特性速览', '更清晰的错误信息、更快的解释器...',
 'Python 3.12必知新特性', 1, 0, NOW() - INTERVAL 18 DAY, NOW() - INTERVAL 18 DAY, NOW() - INTERVAL 18 DAY, 780,
 45, 12, 23, 'Python312,新特性,类型系统'),

('A2024000007', 'U20240006', 'C001', 'Django 5.0 异步编程实战', '从ASGI到异步ORM...', 'Django异步编程完全指南', 1, 0,
 NOW() - INTERVAL 17 DAY, NOW() - INTERVAL 17 DAY, NOW() - INTERVAL 17 DAY, 560, 34, 8, 17,
 'Django,异步编程,ASGI,Python'),

('A2024000008', 'U20240007', 'C001', 'FastAPI 最佳实践：从入门到部署', '依赖注入、认证、中间件...',
 '构建高性能API的完整指南', 1, 0, NOW() - INTERVAL 16 DAY, NOW() - INTERVAL 16 DAY, NOW() - INTERVAL 16 DAY,
 1450, 98, 24, 45, 'FastAPI,Python,API,RESTful'),

-- MySQL -> C004 (数据库)
('A2024000005', 'U20240002', 'C004', 'MySQL 8.0 索引优化实战', '从执行计划到索引下推...', 'MySQL索引优化的20个技巧',
 1, 0, NOW() - INTERVAL 20 DAY, NOW() - INTERVAL 20 DAY, NOW() - INTERVAL 20 DAY, 3120, 234, 45, 98,
 'MySQL,索引优化,执行计划,慢查询'),

-- 前端开发相关 -> C003 (前端开发)
('A2024000009', 'U20240008', 'C003', 'Vue 3.4 响应式原理揭秘', 'Proxy、依赖收集、派发更新...', '手写Vue3响应式系统', 1,
 0, NOW() - INTERVAL 15 DAY, NOW() - INTERVAL 15 DAY, NOW() - INTERVAL 15 DAY, 2340, 167, 34, 89,
 'Vue3,响应式,Proxy,源码'),

('A2024000010', 'U20240009', 'C003', 'React 18 并发渲染详解', 'Transition、Suspense、useDeferredValue...',
 'React并发特性实战', 1, 0, NOW() - INTERVAL 14 DAY, NOW() - INTERVAL 14 DAY, NOW() - INTERVAL 14 DAY, 1980, 145,
 29, 67, 'React18,并发渲染,Transition,Suspense'),

('A2024000011', 'U20240010', 'C003', 'TypeScript 类型体操进阶', '泛型、条件类型、映射类型...',
 '30个TypeScript高级类型技巧', 1, 0, NOW() - INTERVAL 13 DAY, NOW() - INTERVAL 13 DAY, NOW() - INTERVAL 13 DAY,
 890, 78, 15, 34, 'TypeScript,类型系统,泛型'),

-- Kubernetes/容器 -> C005 (运维部署)
('A2024000013', 'U20240012', 'C005', 'Kubernetes 微服务部署最佳实践', 'Docker镜像优化、Helm、Istio...',
 'K8s部署微服务完整流程', 1, 0, NOW() - INTERVAL 11 DAY, NOW() - INTERVAL 11 DAY, NOW() - INTERVAL 11 DAY, 890,
 67, 18, 34, 'K8s,Kubernetes,容器化,DevOps'),

-- Redis -> C004 (数据库)
('A2024000014', 'U20240013', 'C004', 'Redis 7.0 核心数据结构与使用场景', 'String、Hash、ZSet、Geo...',
 'Redis实战的20个场景', 1, 0, NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 10 DAY, 2340,
 178, 36, 87, 'Redis,缓存,数据结构,高并发'),

('A2024000015', 'U20240014', 'C004', 'Redis 分布式锁的正确实现', 'Redisson、Lua脚本、看门狗...', '分布式锁避坑指南', 1,
 0, NOW() - INTERVAL 9 DAY, NOW() - INTERVAL 9 DAY, NOW() - INTERVAL 9 DAY, 1890, 134, 29, 67,
 '分布式锁,Redis,Redisson'),

-- 消息队列 -> C002 (后端开发) 或考虑新增 C00204 消息队列子分类
('A2024000016', 'U20240015', 'C00204', 'RocketMQ 5.0 实战与原理', '顺序消息、事务消息、延迟消息...',
 'RocketMQ核心特性解析', 1, 0, NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 8 DAY, 670, 45,
 12, 23, 'RocketMQ,消息队列,分布式'),

('A2024000017', 'U20240016', 'C00204', 'Kafka 3.5 高性能设计解析', '零拷贝、顺序写入、分区机制...', 'Kafka为什么这么快',
 1, 0, NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 7 DAY, 1450, 98, 21, 45,
 'Kafka,消息队列,高性能'),

-- MongoDB -> C004 (数据库)
('A2024000018', 'U20240017', 'C004', 'MongoDB 7.0 聚合管道实战', '$lookup、$group、$project...', 'MongoDB复杂查询指南',
 1, 0, NOW() - INTERVAL 6 DAY, NOW() - INTERVAL 6 DAY, NOW() - INTERVAL 6 DAY, 560, 34, 9, 17,
 'MongoDB,NoSQL,聚合查询'),

-- Elasticsearch -> C004 (数据库)
('A2024000019', 'U20240018', 'C004', 'Elasticsearch 8.0 搜索引擎优化', '分词器、倒排索引、评分算法...',
 'ES搜索性能调优', 1, 0, NOW() - INTERVAL 5 DAY, NOW() - INTERVAL 5 DAY, NOW() - INTERVAL 5 DAY, 780, 56, 14, 28,
 'Elasticsearch,搜索引擎,全文检索');