-- ========================================
-- 用户 API 密钥配置表
-- 每个用户可以自定义自己的 API Key
-- ========================================

create table if not exists user_api_config
(
    id          bigint auto_increment comment 'id' primary key,
    userId      bigint                             not null comment '用户ID',
    configKey   varchar(50)                        not null comment '配置键：DASHSCOPE_API_KEY / PEXELS_API_KEY / OPENAI_API_KEY',
    configValue varchar(500)                       not null comment '配置值（API Key）',
    updateTime  datetime default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    createTime  datetime default CURRENT_TIMESTAMP not null comment '创建时间',
    UNIQUE KEY uk_userId_configKey (userId, configKey),
    INDEX idx_userId (userId)
) comment '用户 API 密钥配置表' collate = utf8mb4_unicode_ci;
