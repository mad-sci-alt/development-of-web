# 快速修复指南

## 问题1: 价格历史表不存在

### 解决方案
执行以下SQL脚本创建价格历史表：

```sql
USE ebusi_db;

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
```

或者直接执行文件：`backend/src/main/resources/db/fix_price_history.sql`

### 执行方式
1. 使用MySQL客户端连接数据库
2. 执行上述SQL语句
3. 重启后端服务

## 问题2: 用户管理模块一直加载

### 可能原因
1. API响应格式问题
2. 数据库查询异常
3. 前端API调用问题

### 检查步骤
1. 打开浏览器开发者工具（F12）
2. 查看Network标签，找到 `/api/admin/users` 请求
3. 查看响应内容，确认返回格式
4. 查看Console标签，查看是否有错误信息

### 已修复内容
- 添加了异常处理和日志
- 改进了前端错误处理
- 添加了调试日志

## 问题3: 购物车空状态优化

### 已实现
- 添加了美观的空状态提示
- 添加了"去购物"按钮，跳转到商品列表页
- 优化了文字描述

## 测试步骤

### 1. 修复价格历史表
```bash
# 连接MySQL
mysql -u root -p

# 执行SQL
source backend/src/main/resources/db/fix_price_history.sql
```

### 2. 重启后端服务
```bash
cd backend
mvn spring-boot:run
```

### 3. 测试调价功能
- 登录管理员后台
- 进入商品管理
- 点击"调价"按钮
- 输入新价格和原因
- 应该可以成功保存

### 4. 测试用户管理
- 登录管理员后台
- 进入用户管理
- 应该能看到所有用户列表

### 5. 测试购物车
- 未登录状态下访问购物车（会跳转到登录）
- 登录后访问空购物车
- 应该看到"去购物"按钮
- 点击按钮应该跳转到商品列表页

