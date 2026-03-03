-- 校园外卖配送管理信息系统数据库脚本
-- 数据库: campus_takeout

-- 创建数据库
CREATE DATABASE IF NOT EXISTS campus_takeout DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE campus_takeout;

-- 1. 用户表（基础信息，所有角色的公共信息）
CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码（加密存储）',
    `role` VARCHAR(20) NOT NULL COMMENT '角色：admin-管理员, student-学生, shop-商家, delivery-配送员',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
    `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态：0-待审核, 1-正常, 2-禁用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    UNIQUE KEY `uk_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 管理员表（扩展信息）
CREATE TABLE IF NOT EXISTS `admin` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '关联用户ID',
    `admin_level` TINYINT DEFAULT 1 COMMENT '管理员等级：1-普通管理员, 2-超级管理员',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_id` (`user_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 3. 学生表（扩展信息）
CREATE TABLE IF NOT EXISTS `student` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '关联用户ID',
    `student_no` VARCHAR(50) DEFAULT NULL COMMENT '学号',
    `dormitory` VARCHAR(100) DEFAULT NULL COMMENT '宿舍地址',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_id` (`user_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- 4. 商家表（扩展信息）
CREATE TABLE IF NOT EXISTS `shop` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '商家ID',
    `user_id` BIGINT NOT NULL COMMENT '关联用户ID',
    `shop_name` VARCHAR(100) NOT NULL COMMENT '店铺名称',
    `shop_desc` TEXT DEFAULT NULL COMMENT '店铺描述',
    `shop_address` VARCHAR(255) DEFAULT NULL COMMENT '店铺地址',
    `shop_phone` VARCHAR(20) DEFAULT NULL COMMENT '店铺电话',
    `shop_image` VARCHAR(255) DEFAULT NULL COMMENT '店铺图片',
    `business_hours` VARCHAR(100) DEFAULT NULL COMMENT '营业时间',
    `rating` DECIMAL(2,1) DEFAULT 5.0 COMMENT '评分（1-5分）',
    `sales_count` INT DEFAULT 0 COMMENT '销量',
    `category` VARCHAR(50) DEFAULT NULL COMMENT '店铺分类',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_id` (`user_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家表';

-- 5. 配送员表（扩展信息）
CREATE TABLE IF NOT EXISTS `delivery` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `user_id` BIGINT NOT NULL COMMENT '关联用户ID',
    `work_no` VARCHAR(50) DEFAULT NULL COMMENT '工号',
    `id_card` VARCHAR(18) DEFAULT NULL COMMENT '身份证号',
    `delivery_count` INT DEFAULT 0 COMMENT '配送单数',
    `rating` DECIMAL(2,1) DEFAULT 5.0 COMMENT '评分（1-5分）',
    `status` TINYINT DEFAULT 1 COMMENT '工作状态：0-休息中, 1-工作中',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_id` (`user_id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配送员表';

-- 6. 菜品表
CREATE TABLE IF NOT EXISTS `dish` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '菜品ID',
    `shop_id` BIGINT NOT NULL COMMENT '所属商家ID',
    `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
    `dish_desc` TEXT DEFAULT NULL COMMENT '菜品描述',
    `price` DECIMAL(10,2) NOT NULL COMMENT '价格',
    `original_price` DECIMAL(10,2) DEFAULT NULL COMMENT '原价',
    `dish_image` VARCHAR(255) DEFAULT NULL COMMENT '菜品图片',
    `category` VARCHAR(50) DEFAULT NULL COMMENT '菜品分类',
    `stock` INT DEFAULT 999 COMMENT '库存',
    `sales_count` INT DEFAULT 0 COMMENT '销量',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-下架, 1-上架',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    FOREIGN KEY (`shop_id`) REFERENCES `shop`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- 7. 订单表
CREATE TABLE IF NOT EXISTS `order` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    `order_no` VARCHAR(50) NOT NULL COMMENT '订单编号',
    `user_id` BIGINT NOT NULL COMMENT '下单用户ID（学生）',
    `shop_id` BIGINT NOT NULL COMMENT '商家ID',
    `delivery_id` BIGINT DEFAULT NULL COMMENT '配送员ID',
    `total_amount` DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
    `delivery_fee` DECIMAL(10,2) DEFAULT 0.00 COMMENT '配送费',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '订单备注',
    `address` VARCHAR(255) NOT NULL COMMENT '配送地址',
    `contact_name` VARCHAR(50) DEFAULT NULL COMMENT '联系人姓名',
    `contact_phone` VARCHAR(20) DEFAULT NULL COMMENT '联系人电话',
    `status` TINYINT NOT NULL DEFAULT 0 COMMENT '订单状态：0-待支付, 1-已支付/待接单, 2-商家已接单, 3-配送中, 4-已送达, 5-已完成, 6-已取消',
    `pay_status` TINYINT DEFAULT 0 COMMENT '支付状态：0-未支付, 1-已支付, 2-已退款',
    `pay_time` DATETIME DEFAULT NULL COMMENT '支付时间',
    `accept_time` DATETIME DEFAULT NULL COMMENT '商家接单时间',
    `delivery_time` DATETIME DEFAULT NULL COMMENT '配送员接单时间',
    `arrive_time` DATETIME DEFAULT NULL COMMENT '送达时间',
    `complete_time` DATETIME DEFAULT NULL COMMENT '完成时间',
    `cancel_time` DATETIME DEFAULT NULL COMMENT '取消时间',
    `cancel_reason` VARCHAR(255) DEFAULT NULL COMMENT '取消原因',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`shop_id`) REFERENCES `shop`(`id`),
    FOREIGN KEY (`delivery_id`) REFERENCES `delivery`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 8. 订单明细表
CREATE TABLE IF NOT EXISTS `order_item` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
    `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称（快照）',
    `dish_image` VARCHAR(255) DEFAULT NULL COMMENT '菜品图片（快照）',
    `price` DECIMAL(10,2) NOT NULL COMMENT '单价（快照）',
    `quantity` INT NOT NULL COMMENT '数量',
    `subtotal` DECIMAL(10,2) NOT NULL COMMENT '小计金额',
    PRIMARY KEY (`id`),
    FOREIGN KEY (`order_id`) REFERENCES `order`(`id`) ON DELETE CASCADE,
    FOREIGN KEY (`dish_id`) REFERENCES `dish`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

-- 9. 评价表
CREATE TABLE IF NOT EXISTS `comment` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '评价ID',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `user_id` BIGINT NOT NULL COMMENT '评价用户ID',
    `target_id` BIGINT NOT NULL COMMENT '被评价对象ID（商家或配送员）',
    `target_type` TINYINT NOT NULL COMMENT '被评价类型：1-商家, 2-配送员',
    `rating` TINYINT NOT NULL COMMENT '评分（1-5分）',
    `content` TEXT DEFAULT NULL COMMENT '评价内容',
    `reply` TEXT DEFAULT NULL COMMENT '商家/配送员回复',
    `reply_time` DATETIME DEFAULT NULL COMMENT '回复时间',
    `is_anonymous` TINYINT DEFAULT 0 COMMENT '是否匿名：0-否, 1-是',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    FOREIGN KEY (`order_id`) REFERENCES `order`(`id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评价表';

-- 10. 留言表
CREATE TABLE IF NOT EXISTS `message` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '留言ID',
    `user_id` BIGINT NOT NULL COMMENT '留言用户ID',
    `shop_id` BIGINT DEFAULT NULL COMMENT '关联店铺ID',
    `title` VARCHAR(200) NOT NULL COMMENT '留言标题',
    `content` TEXT NOT NULL COMMENT '留言内容',
    `reply` TEXT DEFAULT NULL COMMENT '回复内容',
    `reply_time` DATETIME DEFAULT NULL COMMENT '回复时间',
    `status` TINYINT DEFAULT 0 COMMENT '状态：0-未回复, 1-已回复',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`shop_id`) REFERENCES `shop`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='留言表';

-- 插入默认管理员账号（密码：admin123，实际使用需要加密）
-- 注意：生产环境请使用加密后的密码
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `phone`, `status`) VALUES 
('admin', 'admin123', 'admin', '系统管理员', '13800000000', 1);

INSERT INTO `admin` (`user_id`, `admin_level`) VALUES 
(LAST_INSERT_ID(), 2);

-- 插入测试数据（可选）
-- 测试学生
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `phone`, `status`) VALUES 
('student1', '123456', 'student', '张三', '13800000001', 1);
SET @student_id = LAST_INSERT_ID();
INSERT INTO `student` (`user_id`, `student_no`, `dormitory`) VALUES 
(@student_id, '2024001', 'A栋101');

-- 测试商家
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `phone`, `status`) VALUES 
('shop1', '123456', 'shop', '李老板', '13800000002', 1);
SET @shop_user_id = LAST_INSERT_ID();
INSERT INTO `shop` (`user_id`, `shop_name`, `shop_desc`, `shop_address`, `shop_phone`, `business_hours`, `category`) VALUES 
(@shop_user_id, '美味快餐店', '主营各类快餐', '校园美食街1号', '13800000002', '09:00-22:00', '快餐');
SET @shop_id = LAST_INSERT_ID();

-- 测试菜品
INSERT INTO `dish` (`shop_id`, `dish_name`, `dish_desc`, `price`, `original_price`, `category`, `stock`) VALUES 
(@shop_id, '宫保鸡丁', '经典川菜，口味正宗', 18.00, 22.00, '热菜', 100),
(@shop_id, '鱼香肉丝', '酸甜可口，下饭神器', 16.00, 20.00, '热菜', 100),
(@shop_id, '番茄炒蛋', '家常美味，营养丰富', 12.00, 15.00, '热菜', 100);

-- 测试配送员
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `phone`, `status`) VALUES 
('delivery1', '123456', 'delivery', '王配送', '13800000003', 1);
SET @delivery_user_id = LAST_INSERT_ID();
INSERT INTO `delivery` (`user_id`, `work_no`, `status`) VALUES 
(@delivery_user_id, 'D001', 1);

COMMIT;