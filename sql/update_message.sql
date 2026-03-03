-- 更新留言表，添加 shop_id 字段
USE campus_takeout;

-- 直接添加字段（如果已存在会报错，但我们可以忽略）
ALTER TABLE message ADD COLUMN shop_id BIGINT DEFAULT NULL COMMENT '关联店铺ID' AFTER user_id;

-- 查看表结构
DESCRIBE message;
