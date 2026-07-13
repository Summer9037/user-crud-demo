-- ========================================
-- user_db 初始化脚本
-- 数据库：MySQL 8.0+
-- 字符集：utf8mb4
-- ========================================

CREATE DATABASE IF NOT EXISTS user_db DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE user_db;

DROP TABLE IF EXISTS user;

CREATE TABLE user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键 ID',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    age INT COMMENT '年龄',
    email VARCHAR(100) COMMENT '邮箱',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除(0未删/1已删)',
    INDEX idx_name (name),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 初始数据
INSERT INTO user (name, age, email) VALUES
('Summer', 23, '1885179903@163.com'),
('张三', 25, 'zhangsan@baiwang.com'),
('李四', 28, 'lisi@baiwang.com'),
('王五', 30, 'wangwu@baiwang.com');

-- 验证
SELECT * FROM user;
