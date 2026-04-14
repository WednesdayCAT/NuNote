-- MySQL 8.0 用户管理库表与初始管理员
-- 默认账号: admin  密码: 123456

CREATE DATABASE IF NOT EXISTS user_manage DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE user_manage;

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    username VARCHAR(64) NOT NULL COMMENT '用户名',
    password VARCHAR(128) NOT NULL COMMENT 'BCrypt 密码',
    phone VARCHAR(20) NOT NULL COMMENT '手机号',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '0-禁用 1-启用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户';

-- 密码为 123456 的 BCrypt 哈希（Spring BCryptPasswordEncoder）
INSERT INTO sys_user (username, password, phone, status)
VALUES (
    'admin',
    '$2a$10$QRn/xUWSdTlNiX1CiAjU4OzATwrxN5JcImTJoQ.fT7TOroQKeXgEG',
    '13800138000',
    1
) ON DUPLICATE KEY UPDATE username = username;
