# 添加文章风格字段
# @author AI��д����

use ai_passage_creator;

-- �?article 表添�?style 字段（文章风格）
ALTER TABLE article
    ADD COLUMN style VARCHAR(20) NULL COMMENT '文章风格：tech/emotional/educational/humorous' AFTER topic;
