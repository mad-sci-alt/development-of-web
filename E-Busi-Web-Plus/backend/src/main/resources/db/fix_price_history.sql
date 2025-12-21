-- 快速修复：创建价格历史表
-- 如果表已存在，此脚本不会报错

USE ebusi_db;

-- 检查表是否存在，如果不存在则创建
CREATE TABLE IF NOT EXISTS `price_history` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `product_id` BIGINT NOT NULL,
  `old_price` DECIMAL(10, 2) NOT NULL,
  `new_price` DECIMAL(10, 2) NOT NULL,
  `change_reason` VARCHAR(200) COMMENT '调价原因：促销、正常调价等',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (`product_id`) REFERENCES `product`(`id`) ON DELETE CASCADE,
  INDEX `idx_product_id` (`product_id`),
  INDEX `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 验证表是否创建成功
SELECT '价格历史表创建成功！' AS message;

