# E-Busi-Web-Plus 电商平台

基于前后端分离架构的电商网站项目，包含完整的用户购物流程和管理员后台管理功能。

## 项目结构

```
E-Busi-Web-Plus/
├── backend/              # 后端Spring Boot项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/ebusi/
│   │   │   │       ├── config/      # 配置类
│   │   │   │       ├── controller/  # 控制器
│   │   │   │       ├── entity/      # 实体类
│   │   │   │       ├── mapper/      # MyBatis Mapper接口
│   │   │   │       ├── service/     # 服务层
│   │   │   │       └── util/        # 工具类
│   │   │   └── resources/
│   │   │       ├── mapper/          # MyBatis XML映射文件
│   │   │       ├── db/              # 数据库脚本
│   │   │       └── application.yml  # 配置文件
│   │   └── pom.xml
└── frontend/             # 前端Vue 3项目
    ├── src/
    │   ├── api/          # API接口
    │   ├── components/   # 组件
    │   ├── router/       # 路由配置
    │   ├── store/        # Vuex状态管理
    │   ├── views/        # 页面组件
    │   │   └── admin/    # 管理员页面
    │   ├── App.vue
    │   └── main.js
    ├── package.json
    └── vite.config.js
```

## 技术栈

### 后端
- Spring Boot 3.4.12

- Java 17
- MyBatis 3.0.3
- MySQL 5.1.48
- Maven
- Lombok
- JWT

### 前端
- Vue 3.4.19
- Vue Router 4.3.0
- Vuex 4.0.2
- Element Plus 2.13.0
- Axios 1.13.2
- Vite 5.1.4

## 功能特性

### 用户端功能
- ✅ 商品浏览和搜索
- ✅ 商品详情查看
- ✅ 用户注册和登录
- ✅ 购物车管理
- ✅ 商品收藏
- ✅ 订单创建和支付
- ✅ 个人中心

### 管理员端功能
- ✅ 商品管理（增删改查）
- ✅ 商品分类管理
- ✅ 订单管理
- ✅ 用户管理
- ✅ **库存阈值设置和低库存提醒** ⭐

### 库存预警功能
管理员可以：
1. 设置库存预警阈值
2. 在管理后台顶部看到醒目的低库存提醒
3. 查看低库存商品详情列表
4. 快速跳转到商品管理页面进行补货

## 快速开始

### 1. 数据库配置

执行 `backend/src/main/resources/db/schema.sql` 创建数据库和表结构。

修改 `backend/src/main/resources/application.yml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/ebusi_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: root
```

### 2. 启动后端

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端服务将在 `http://localhost:8080` 启动。

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端服务将在 `http://localhost:3000` 启动。

### 4. 默认账号

- **管理员账号**: admin / admin123
- **普通用户**: 需要注册

## API接口

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册

### 商品接口
- `GET /api/products` - 获取商品列表
- `GET /api/products/{id}` - 获取商品详情
- `POST /api/products` - 创建商品（管理员）
- `PUT /api/products/{id}` - 更新商品（管理员）
- `DELETE /api/products/{id}` - 删除商品（管理员）

### 购物车接口
- `GET /api/cart` - 获取购物车
- `POST /api/cart` - 添加到购物车
- `DELETE /api/cart/{id}` - 删除购物车项

### 订单接口
- `GET /api/orders` - 获取用户订单
- `POST /api/orders` - 创建订单
- `PUT /api/orders/{id}/pay` - 支付订单

### 管理员接口
- `GET /api/admin/low-stock-products` - 获取低库存商品
- `GET /api/admin/stock-threshold` - 获取库存阈值
- `PUT /api/admin/stock-threshold` - 设置库存阈值

## 项目特色

1. **Apple风格UI设计** - 参考Apple官网的简洁优雅设计风格
2. **前后端分离** - 清晰的架构分离，便于维护和扩展
3. **JWT认证** - 安全的用户认证机制
4. **库存预警系统** - 智能的库存管理提醒功能
5. **响应式设计** - 适配不同屏幕尺寸

## 开发说明

### 后端开发
- 使用MyBatis进行数据库操作
- 所有Mapper接口需要对应的XML映射文件
- JWT token在请求头中传递：`Authorization: Bearer {token}`

### 前端开发
- 使用Vue 3 Composition API
- Element Plus组件库
- Vuex进行状态管理
- Axios进行HTTP请求

## 许可证

MIT License

