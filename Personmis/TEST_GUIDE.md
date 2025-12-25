# 测试指南 - Personnel Management System

## 前置准备

### 1. 数据库准备

1. 创建MySQL数据库：
```sql
CREATE DATABASE personmis CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行初始化脚本：
```bash
mysql -u root -p personmis < init.sql
```

3. 修改数据库配置（如需要）：
编辑 `backend/src/main/resources/application.yml` 和 `application-dev.yml`，修改数据库连接信息。

### 2. 后端启动

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 启动。

### 3. 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端将在 `http://localhost:3000` 启动。

## API测试

### 测试部门管理API

```bash
# 获取所有部门
curl http://localhost:8080/api/departments

# 新增部门
curl -X POST http://localhost:8080/api/departments \
  -H "Content-Type: application/json" \
  -d '{"name":"技术部","parentId":1}'

# 更新部门
curl -X PUT http://localhost:8080/api/departments \
  -H "Content-Type: application/json" \
  -d '{"id":1,"name":"技术研发部","parentId":1}'

# 删除部门
curl -X DELETE http://localhost:8080/api/departments/1
```

### 测试职位管理API

```bash
# 获取所有职位
curl http://localhost:8080/api/positions

# 新增职位
curl -X POST http://localhost:8080/api/positions \
  -H "Content-Type: application/json" \
  -d '{"name":"高级工程师","level":"Senior"}'
```

### 测试员工管理API

```bash
# 获取员工列表（分页）
curl "http://localhost:8080/api/employees?pageNum=1&pageSize=10"

# 新增员工
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name":"张三",
    "gender":"Male",
    "phone":"13800138000",
    "deptId":3,
    "positionId":4,
    "status":"Probation",
    "joinDate":"2024-01-01"
  }'
```

### 测试调岗功能

```bash
# 创建调岗记录（会自动更新员工部门/职位）
curl -X POST http://localhost:8080/api/job-transfers \
  -H "Content-Type: application/json" \
  -d '{
    "employeeId":1,
    "newDept":2,
    "newPos":3,
    "transferDate":"2024-02-01",
    "reason":"工作需要"
  }'

# 查询调岗历史
curl http://localhost:8080/api/job-transfers/employee/1
```

### 测试离职功能

```bash
# 处理离职（会自动更新员工状态为Resigned）
curl -X POST http://localhost:8080/api/resignations/process \
  -H "Content-Type: application/json" \
  -d '{
    "employeeId":1,
    "resignDate":"2024-03-01",
    "reason":"个人原因"
  }'
```

### 测试报表API

```bash
# 新员工报表
curl "http://localhost:8080/api/reports/new-employees?startDate=2024-01-01&endDate=2024-12-31&pageNum=1&pageSize=10"

# 离职员工报表
curl "http://localhost:8080/api/reports/resigned-employees?startDate=2024-01-01&endDate=2024-12-31&pageNum=1&pageSize=10"

# 调岗报表
curl "http://localhost:8080/api/reports/job-transfers?startDate=2024-01-01&endDate=2024-12-31&pageNum=1&pageSize=10"
```

## 功能测试清单

### Phase 1: 基础功能
- [x] 部门管理 - CRUD操作
- [x] 职位管理 - CRUD操作

### Phase 2: 核心员工生命周期
- [x] 员工管理 - 新增/更新员工
- [x] 试用期管理 - 记录和管理试用期
- [x] 调岗管理 - 记录调岗并自动更新员工信息
- [x] 离职管理 - 处理离职并自动更新状态

### Phase 3: 报表功能
- [x] 新员工报表 - 按日期范围查询
- [x] 离职员工报表 - 按日期范围查询
- [x] 调岗报表 - 按日期范围查询

## 前端功能测试

1. 打开浏览器访问 `http://localhost:3000`
2. 测试各个模块的CRUD功能
3. 验证分页功能
4. 测试表单验证
5. 测试数据联动（如员工选择部门/职位）

## 常见问题

### 1. 数据库连接失败
- 检查MySQL服务是否启动
- 检查数据库配置是否正确
- 检查数据库是否存在

### 2. 端口冲突
- 修改 `application.yml` 中的端口号
- 修改 `vite.config.js` 中的端口号

### 3. CORS错误
- 检查 `WebConfig.java` 中的CORS配置
- 确保前端请求的baseURL正确

### 4. 分页不生效
- 检查PageHelper配置
- 确保Service层使用了PageHelper.startPage()

## 项目结构验证

确保以下文件存在：

**后端：**
- ✅ `PersonmisApplication.java` - 主启动类
- ✅ `controller/` - 7个Controller
- ✅ `service/` - 7个Service接口和实现
- ✅ `mapper/` - 6个Mapper接口
- ✅ `resources/mapper/` - 6个XML映射文件
- ✅ `entity/` - 6个实体类
- ✅ `dto/request/` - 请求DTO类

**前端：**
- ✅ `main.js` - 入口文件
- ✅ `App.vue` - 根组件
- ✅ `router/index.js` - 路由配置
- ✅ `components/Layout.vue` - 布局组件
- ✅ `api/` - API请求封装
- ✅ `views/` - 7个页面组件

