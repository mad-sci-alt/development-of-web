# Postman API 测试指南

## 基础配置

### 1. 服务器地址
- **Base URL**: `http://localhost:8080/api`
- **完整URL格式**: `http://localhost:8080/api/{endpoint}`

### 2. 请求头设置
所有需要认证的接口都需要在Headers中添加：
```
Authorization: Bearer {token}
Content-Type: application/json
```

---

## 一、认证接口 (无需Token)

### 1. 用户注册
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/auth/register`

**Headers**:
```
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "username": "testuser",
  "password": "123456",
  "email": "test@example.com",
  "phone": "13800138000"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "注册成功"
}
```

---

### 2. 用户登录
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/auth/login`

**Headers**:
```
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "user": {
      "id": 1,
      "username": "admin",
      "email": "admin@ebusi.com",
      "role": "ADMIN"
    }
  }
}
```

**⚠️ 重要**: 保存返回的 `token` 值，后续所有需要认证的接口都需要使用它。

---

## 二、商品接口

### 1. 获取商品列表（支持搜索和分类筛选）
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/products`

**查询参数 (Query Params)**:
- `name`: 商品名称（模糊搜索，可选）
- `categoryId`: 分类ID（可选）

**示例1 - 获取所有商品**:
```
GET http://localhost:8080/api/products
```

**示例2 - 按名称搜索**:
```
GET http://localhost:8080/api/products?name=iPhone
```

**示例3 - 按分类筛选**:
```
GET http://localhost:8080/api/products?categoryId=1
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "name": "iPhone 15 Pro",
      "description": "最新款苹果手机",
      "price": 7999.00,
      "stock": 50,
      "image": "/api/uploads/xxx.jpg",
      "categoryId": 1,
      "status": 1,
      "createTime": "2024-01-01T10:00:00",
      "updateTime": "2024-01-01T10:00:00"
    }
  ]
}
```

---

### 2. 获取商品详情
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/products/{id}`

**示例**:
```
GET http://localhost:8080/api/products/1
```

---

### 3. 创建商品（管理员）
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/products`

**Headers**:
```
Authorization: Bearer {token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "name": "MacBook Pro 16",
  "description": "专业级笔记本电脑",
  "price": 19999.00,
  "stock": 30,
  "image": "/api/uploads/macbook.jpg",
  "categoryId": 1,
  "status": 1
}
```

---

### 4. 更新商品（管理员）
**请求方式**: `PUT`  
**URL**: `http://localhost:8080/api/products/{id}`

**Headers**:
```
Authorization: Bearer {token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "name": "MacBook Pro 16 更新版",
  "description": "专业级笔记本电脑（已更新）",
  "price": 18999.00,
  "stock": 25,
  "image": "/api/uploads/macbook-new.jpg",
  "categoryId": 1,
  "status": 1
}
```

---

### 5. 删除商品（管理员）
**请求方式**: `DELETE`  
**URL**: `http://localhost:8080/api/products/{id}`

**Headers**:
```
Authorization: Bearer {token}
```

---

## 三、购物车接口（需要登录）

### 1. 获取购物车
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/cart`

**Headers**:
```
Authorization: Bearer {token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "userId": 1,
      "productId": 1,
      "quantity": 2,
      "productName": "iPhone 15 Pro",
      "productImage": "/api/uploads/iphone.jpg",
      "price": 7999.00
    }
  ]
}
```

---

### 2. 添加到购物车
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/cart`

**Headers**:
```
Authorization: Bearer {token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "productId": 1,
  "quantity": 1
}
```

---

### 3. 删除购物车项
**请求方式**: `DELETE`  
**URL**: `http://localhost:8080/api/cart/{id}`

**Headers**:
```
Authorization: Bearer {token}
```

---

## 四、订单接口（需要登录）

### 1. 获取订单列表
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/orders`

**Headers**:
```
Authorization: Bearer {token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "orderNo": "ORD20240101001",
      "userId": 1,
      "totalAmount": 15998.00,
      "status": 0,
      "address": "北京市朝阳区xxx",
      "receiver": "张三",
      "phone": "13800138000",
      "createTime": "2024-01-01T10:00:00"
    }
  ]
}
```

---

### 2. 创建订单
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/orders`

**Headers**:
```
Authorization: Bearer {token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "totalAmount": 15998.00,
  "address": "北京市朝阳区xxx街道xxx号",
  "receiver": "张三",
  "phone": "13800138000",
  "items": [
    {
      "productId": 1,
      "productName": "iPhone 15 Pro",
      "productImage": "/api/uploads/iphone.jpg",
      "price": 7999.00,
      "quantity": 2,
      "subtotal": 15998.00
    }
  ]
}
```

---

### 3. 支付订单
**请求方式**: `PUT`  
**URL**: `http://localhost:8080/api/orders/{id}/pay`

**Headers**:
```
Authorization: Bearer {token}
```

---

## 五、收藏接口（需要登录）

### 1. 获取收藏列表
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/favorites`

**Headers**:
```
Authorization: Bearer {token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "userId": 1,
      "productId": 1,
      "productName": "iPhone 15 Pro",
      "productImage": "/api/uploads/iphone.jpg",
      "productPrice": 7999.00,
      "createTime": "2024-01-01T10:00:00"
    }
  ]
}
```

---

### 2. 添加收藏
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/favorites`

**Headers**:
```
Authorization: Bearer {token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "productId": 1
}
```

---

### 3. 取消收藏
**请求方式**: `DELETE`  
**URL**: `http://localhost:8080/api/favorites/{productId}`

**Headers**:
```
Authorization: Bearer {token}
```

---

## 六、管理员接口（需要管理员权限）

### 1. 获取所有用户
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/admin/users`

**Headers**:
```
Authorization: Bearer {admin_token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "username": "admin",
      "email": "admin@ebusi.com",
      "phone": "",
      "role": "ADMIN",
      "createTime": "2024-01-01T10:00:00"
    }
  ]
}
```

---

### 2. 删除用户
**请求方式**: `DELETE`  
**URL**: `http://localhost:8080/api/admin/users/{id}`

**Headers**:
```
Authorization: Bearer {admin_token}
```

---

### 3. 获取低库存商品
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/admin/low-stock-products`

**Headers**:
```
Authorization: Bearer {admin_token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "products": [
      {
        "id": 6,
        "name": "有机茶叶",
        "stock": 5,
        "price": 299.00
      }
    ],
    "threshold": 10,
    "count": 1
  }
}
```

---

### 4. 获取库存阈值
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/admin/stock-threshold`

**Headers**:
```
Authorization: Bearer {admin_token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "threshold": 10
  }
}
```

---

### 5. 设置库存阈值
**请求方式**: `PUT`  
**URL**: `http://localhost:8080/api/admin/stock-threshold`

**Headers**:
```
Authorization: Bearer {admin_token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "threshold": 15
}
```

---

### 6. 商品调价
**请求方式**: `PUT`  
**URL**: `http://localhost:8080/api/admin/products/{id}/price`

**Headers**:
```
Authorization: Bearer {admin_token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "price": 7499.00,
  "reason": "促销活动"
}
```

**reason可选值**:
- `"促销活动"`
- `"正常调价"`
- `"清仓处理"`
- `"节日优惠"`

---

## 七、文件上传接口（需要登录）

### 1. 上传图片
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/file/upload`

**Headers**:
```
Authorization: Bearer {token}
```

**Body (form-data)**:
- Key: `file` (类型: File)
- Value: 选择本地图片文件

**响应示例**:
```json
{
  "code": 200,
  "message": "上传成功",
  "data": {
    "url": "/api/uploads/a1b2c3d4-e5f6-7890-abcd-ef1234567890.jpg",
    "filename": "a1b2c3d4-e5f6-7890-abcd-ef1234567890.jpg",
    "originalFilename": "product.jpg"
  }
}
```

---

## 八、分类接口

### 1. 获取所有分类
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/categories`

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "name": "电子产品",
      "description": "各类电子设备",
      "createTime": "2024-01-01T10:00:00"
    }
  ]
}
```

---

### 2. 创建分类（管理员）
**请求方式**: `POST`  
**URL**: `http://localhost:8080/api/categories`

**Headers**:
```
Authorization: Bearer {admin_token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "name": "图书音像",
  "description": "各类图书和音像制品"
}
```

---

### 3. 更新分类（管理员）
**请求方式**: `PUT`  
**URL**: `http://localhost:8080/api/categories/{id}`

**Headers**:
```
Authorization: Bearer {admin_token}
Content-Type: application/json
```

**Body (raw JSON)**:
```json
{
  "name": "图书音像（更新）",
  "description": "各类图书和音像制品（已更新）"
}
```

---

### 4. 删除分类（管理员）
**请求方式**: `DELETE`  
**URL**: `http://localhost:8080/api/categories/{id}`

**Headers**:
```
Authorization: Bearer {admin_token}
```

---

## 九、价格历史接口

### 1. 获取商品价格历史
**请求方式**: `GET`  
**URL**: `http://localhost:8080/api/price-history/product/{productId}`

**示例**:
```
GET http://localhost:8080/api/price-history/product/1
```

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": [
    {
      "id": 1,
      "productId": 1,
      "oldPrice": 7999.00,
      "newPrice": 7499.00,
      "changeReason": "促销活动",
      "createTime": "2024-01-15T10:00:00"
    }
  ]
}
```

---

## Postman 使用技巧

### 1. 设置环境变量
在Postman中创建环境变量：
- `base_url`: `http://localhost:8080/api`
- `token`: (登录后保存的token)

然后在URL中使用: `{{base_url}}/auth/login`

### 2. 自动保存Token
在登录接口的Tests标签中添加：
```javascript
if (pm.response.code === 200) {
    var jsonData = pm.response.json();
    if (jsonData.data && jsonData.data.token) {
        pm.environment.set("token", jsonData.data.token);
    }
}
```

### 3. 批量测试流程
1. 先调用登录接口获取token
2. 将token保存到环境变量
3. 其他接口自动使用环境变量中的token

### 4. 测试集合组织
建议按功能模块组织：
- 认证模块
- 商品模块
- 购物车模块
- 订单模块
- 收藏模块
- 管理员模块

---

## 常见错误码

- `200`: 请求成功
- `400`: 请求参数错误
- `401`: 未授权（token无效或过期）
- `403`: 权限不足
- `404`: 资源不存在
- `500`: 服务器内部错误

---

## 测试流程示例

### 完整购物流程测试：

1. **注册用户**
   ```
   POST /api/auth/register
   ```

2. **登录获取Token**
   ```
   POST /api/auth/login
   ```

3. **浏览商品**
   ```
   GET /api/products
   ```

4. **查看商品详情**
   ```
   GET /api/products/1
   ```

5. **添加到购物车**
   ```
   POST /api/cart
   Body: {"productId": 1, "quantity": 1}
   ```

6. **查看购物车**
   ```
   GET /api/cart
   ```

7. **创建订单**
   ```
   POST /api/orders
   Body: {订单信息}
   ```

8. **支付订单**
   ```
   PUT /api/orders/1/pay
   ```

---

## 注意事项

1. **Token有效期**: JWT token通常有有效期，过期后需要重新登录
2. **CORS**: 确保后端CORS配置允许Postman的请求
3. **Content-Type**: POST/PUT请求必须设置 `Content-Type: application/json`
4. **文件上传**: 使用 `form-data` 格式，不是JSON
5. **管理员权限**: 某些接口需要管理员角色，使用普通用户token会返回403

---

## 快速测试脚本

### 使用curl测试登录：
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

### 使用curl测试获取商品（需要token）：
```bash
curl -X GET http://localhost:8080/api/products \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

---

祝测试顺利！🎉

