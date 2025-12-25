# 测试数据说明

## 部门测试数据

文件：`test_data_departments.sql`

包含100条部门测试数据，包括：
- 技术部门（前端、后端、移动开发等）
- 设计部门（UI、UX、视觉设计等）
- 市场部门（市场策划、渠道拓展等）
- 客服部门（客服组、技术支持等）
- 分公司（北京、上海、广州等9个分公司及其下属部门）
- 研发中心（AI、大数据、云计算等）

### 使用方法

```bash
mysql -u root -p personmis < test_data_departments.sql
```

### 验证

执行后会显示：
- 部门总数
- 最新的10条部门记录

## 员工测试数据

文件：`test_data_employees.sql`

包含100条员工测试数据，包括：
- 姓名（使用常见中文姓名）
- 性别（Male/Female）
- 电话（13800000001-13800000100）
- 部门ID（分配到不同的部门）
- 职位ID（分配到不同的职位）
- 状态（Active/Probation）
- 入职日期（2024年1-2月）

### 使用方法

```bash
mysql -u root -p personmis < test_data_employees.sql
```

### 注意事项

执行前请确保：
1. 已执行 `init.sql` 初始化基础数据
2. 数据库中已有足够的部门和职位数据（至少5个部门，7个职位）

### 验证

执行后会显示：
- 员工总数
- 最新的10条员工记录

## 测试分页功能

插入测试数据后，可以通过以下方式测试分页：

### 前端测试
1. 访问 http://localhost:3000
2. 进入"部门管理"页面
3. 测试分页功能（切换页码、修改每页数量）

### API测试
```bash
# 测试部门分页（每页10条）
curl "http://localhost:8080/api/departments?pageNum=1&pageSize=10"

# 测试员工分页（每页20条）
curl "http://localhost:8080/api/employees?pageNum=1&pageSize=20"
```

## 清理测试数据（可选）

如果需要清理测试数据：

```sql
-- 清理部门测试数据（保留初始的5个部门）
DELETE FROM sys_department WHERE id > 5;

-- 清理员工测试数据
DELETE FROM sys_employee WHERE id > 0;
```

