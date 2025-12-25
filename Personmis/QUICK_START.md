# 快速开始指南

## 1. 数据库初始化

```bash
# 创建数据库
mysql -u root -p
CREATE DATABASE personmis CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
exit;

# 导入数据
mysql -u root -p personmis < init.sql
```

## 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

后端启动后访问：http://localhost:8080

## 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端启动后访问：http://localhost:3000

## 4. 功能验证

### 基础数据准备
1. 访问"部门管理"，添加几个部门（如：技术部、人事部、财务部）
2. 访问"职位管理"，添加几个职位（如：Java开发工程师、HR专员）

### 员工管理流程
1. 访问"员工管理"，添加新员工
2. 访问"试用期管理"，为员工创建试用期记录
3. 访问"调岗管理"，记录员工调岗（会自动更新员工信息）
4. 访问"离职管理"，处理员工离职（会自动更新员工状态）

### 报表查看
1. 访问"报表管理"
2. 选择日期范围查询新员工报表
3. 查看离职员工报表
4. 查看调岗报表

## API端点列表

- `GET /api/departments` - 获取所有部门
- `POST /api/departments` - 新增部门
- `PUT /api/departments` - 更新部门
- `DELETE /api/departments/{id}` - 删除部门

- `GET /api/positions` - 获取所有职位
- `POST /api/positions` - 新增职位
- `PUT /api/positions` - 更新职位
- `DELETE /api/positions/{id}` - 删除职位

- `GET /api/employees` - 获取员工列表（分页）
- `POST /api/employees` - 新增员工
- `PUT /api/employees` - 更新员工
- `DELETE /api/employees/{id}` - 删除员工

- `GET /api/probations` - 获取试用期列表（分页）
- `POST /api/probations` - 新增试用期记录
- `PUT /api/probations` - 更新试用期记录
- `DELETE /api/probations/{id}` - 删除试用期记录

- `GET /api/job-transfers` - 获取调岗列表（分页）
- `POST /api/job-transfers` - 创建调岗记录（自动更新员工信息）

- `GET /api/resignations` - 获取离职列表（分页）
- `POST /api/resignations/process` - 处理离职（自动更新员工状态）

- `GET /api/reports/new-employees` - 新员工报表
- `GET /api/reports/resigned-employees` - 离职员工报表
- `GET /api/reports/job-transfers` - 调岗报表

## 技术栈验证

### 后端
- ✅ Spring Boot 3.2.0
- ✅ MyBatis 3.0.3
- ✅ PageHelper 1.4.7
- ✅ Lombok
- ✅ MySQL 8.0.33

### 前端
- ✅ Vue 3 (Composition API)
- ✅ Vite 5.0.5
- ✅ Element Plus 2.4.2
- ✅ Pinia 2.1.7
- ✅ Axios 1.6.2

## 注意事项

1. 确保MySQL服务正在运行
2. 确保8080和3000端口未被占用
3. 首次运行前端需要执行 `npm install`
4. 数据库配置在 `backend/src/main/resources/application.yml`

