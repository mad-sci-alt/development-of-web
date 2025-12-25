# CRUD功能测试检查清单

## 测试环境准备

1. ✅ 数据库已初始化（执行 init.sql）
2. ✅ 后端服务已启动（http://localhost:8080）
3. ✅ 前端服务已启动（http://localhost:3000）

## 模块1：部门管理 (Department)

### ✅ 查询功能 (GET)
- [ ] GET /api/departments - 获取所有部门列表
- [ ] GET /api/departments/{id} - 根据ID获取部门详情
- [ ] GET /api/departments/parent/{parentId} - 根据父部门ID获取子部门

### ✅ 新增功能 (POST)
- [ ] POST /api/departments - 新增部门
  - 测试数据：`{"name":"测试部门","parentId":1}`
  - 验证：返回成功，数据库中新增记录

### ✅ 更新功能 (PUT)
- [ ] PUT /api/departments - 更新部门
  - 测试数据：`{"id":1,"name":"更新后的部门名","parentId":1}`
  - 验证：返回成功，数据库记录已更新

### ✅ 删除功能 (DELETE)
- [ ] DELETE /api/departments/{id} - 删除部门
  - 注意：如果部门下有员工，删除可能失败（外键约束）
  - 验证：返回成功，数据库记录已删除

### 前端测试
- [ ] 页面加载时显示部门列表
- [ ] 点击"新增部门"按钮，弹出对话框
- [ ] 填写表单并提交，列表刷新显示新数据
- [ ] 点击"编辑"按钮，弹出对话框并预填充数据
- [ ] 修改数据并提交，列表更新
- [ ] 点击"删除"按钮，确认后删除成功

---

## 模块2：职位管理 (Position)

### ✅ 查询功能 (GET)
- [ ] GET /api/positions - 获取所有职位列表
- [ ] GET /api/positions/{id} - 根据ID获取职位详情

### ✅ 新增功能 (POST)
- [ ] POST /api/positions - 新增职位
  - 测试数据：`{"name":"测试职位","level":"Senior"}`
  - 验证：返回成功，数据库中新增记录

### ✅ 更新功能 (PUT)
- [ ] PUT /api/positions - 更新职位
  - 测试数据：`{"id":1,"name":"更新后的职位名","level":"Junior"}`
  - 验证：返回成功，数据库记录已更新

### ✅ 删除功能 (DELETE)
- [ ] DELETE /api/positions/{id} - 删除职位
  - 注意：如果职位下有员工，删除可能失败（外键约束）
  - 验证：返回成功，数据库记录已删除

### 前端测试
- [ ] 页面加载时显示职位列表
- [ ] 新增职位功能正常
- [ ] 编辑职位功能正常
- [ ] 删除职位功能正常

---

## 模块3：员工管理 (Employee)

### ✅ 查询功能 (GET)
- [ ] GET /api/employees?pageNum=1&pageSize=10 - 分页获取员工列表
- [ ] GET /api/employees/{id} - 根据ID获取员工详情
- [ ] GET /api/employees/status/{status} - 根据状态获取员工列表
- [ ] GET /api/employees/dept/{deptId} - 根据部门获取员工列表

### ✅ 新增功能 (POST)
- [ ] POST /api/employees - 新增员工
  - 测试数据：
    ```json
    {
      "name":"张三",
      "gender":"Male",
      "phone":"13800138000",
      "deptId":3,
      "positionId":4,
      "status":"Probation",
      "joinDate":"2024-01-01"
    }
    ```
  - 验证：返回成功，数据库中新增记录，默认状态为"Probation"

### ✅ 更新功能 (PUT)
- [ ] PUT /api/employees - 更新员工信息
  - 测试数据：修改员工姓名、部门、职位等
  - 验证：返回成功，数据库记录已更新

### ✅ 删除功能 (DELETE)
- [ ] DELETE /api/employees/{id} - 删除员工
  - 注意：删除员工会级联删除相关的试用期、调岗、离职记录
  - 验证：返回成功，数据库记录已删除

### 前端测试
- [ ] 页面加载时显示员工列表（分页）
- [ ] 分页功能正常（切换页码、每页数量）
- [ ] 新增员工功能正常（包含部门、职位下拉选择）
- [ ] 编辑员工功能正常（表单预填充）
- [ ] 删除员工功能正常
- [ ] 状态标签显示正确（Probation/Active/Resigned）

---

## 模块4：试用期管理 (Probation)

### ✅ 查询功能 (GET)
- [ ] GET /api/probations?pageNum=1&pageSize=10 - 分页获取试用期列表
- [ ] GET /api/probations/{id} - 根据ID获取试用期详情
- [ ] GET /api/probations/employee/{employeeId} - 根据员工ID获取试用期记录

### ✅ 新增功能 (POST)
- [ ] POST /api/probations - 新增试用期记录
  - 测试数据：
    ```json
    {
      "employeeId":1,
      "startDate":"2024-01-01",
      "endDate":"2024-04-01",
      "result":"Pass",
      "remark":"表现优秀"
    }
    ```
  - 验证：返回成功，数据库中新增记录

### ✅ 更新功能 (PUT)
- [ ] PUT /api/probations - 更新试用期记录
  - 测试数据：修改结果、备注等
  - 验证：返回成功，数据库记录已更新

### ✅ 删除功能 (DELETE)
- [ ] DELETE /api/probations/{id} - 删除试用期记录
  - 验证：返回成功，数据库记录已删除

### 前端测试
- [ ] 页面加载时显示试用期列表（分页）
- [ ] 新增试用期功能正常（员工下拉选择）
- [ ] 编辑试用期功能正常
- [ ] 删除试用期功能正常
- [ ] 结果标签显示正确（Pass/Fail/Extended）

---

## 模块5：调岗管理 (JobTransfer)

### ✅ 查询功能 (GET)
- [ ] GET /api/job-transfers?pageNum=1&pageSize=10 - 分页获取调岗列表
- [ ] GET /api/job-transfers/{id} - 根据ID获取调岗详情
- [ ] GET /api/job-transfers/employee/{employeeId} - 根据员工ID获取调岗历史

### ✅ 新增功能 (POST) - 核心功能
- [ ] POST /api/job-transfers - 创建调岗记录
  - 测试数据：
    ```json
    {
      "employeeId":1,
      "newDept":2,
      "newPos":3,
      "transferDate":"2024-02-01",
      "reason":"工作需要"
    }
    ```
  - **重要验证点**：
    1. 调岗记录已创建
    2. 员工的当前部门（dept_id）已更新为新部门
    3. 员工的当前职位（position_id）已更新为新职位
    4. 调岗记录中包含旧部门/职位信息

### 前端测试
- [ ] 页面加载时显示调岗列表（分页）
- [ ] 新增调岗功能正常
- [ ] 创建调岗后，员工信息自动更新（验证员工管理页面）
- [ ] 查看调岗详情功能正常
- [ ] 调岗历史查询功能正常

---

## 模块6：离职管理 (Resignation)

### ✅ 查询功能 (GET)
- [ ] GET /api/resignations?pageNum=1&pageSize=10 - 分页获取离职列表
- [ ] GET /api/resignations/{id} - 根据ID获取离职详情

### ✅ 新增功能 (POST) - 核心功能
- [ ] POST /api/resignations/process - 处理离职
  - 测试数据：
    ```json
    {
      "employeeId":1,
      "resignDate":"2024-03-01",
      "reason":"个人原因"
    }
    ```
  - **重要验证点**：
    1. 离职记录已创建
    2. 员工状态（status）已更新为"Resigned"
    3. 员工管理页面中该员工状态显示为"已离职"

### 前端测试
- [ ] 页面加载时显示离职列表（分页）
- [ ] 处理离职功能正常
- [ ] 处理离职后，员工状态自动更新（验证员工管理页面）
- [ ] 查看离职详情功能正常

---

## 模块7：报表管理 (Report)

### ✅ 新员工报表
- [ ] GET /api/reports/new-employees?startDate=2024-01-01&endDate=2024-12-31&pageNum=1&pageSize=10
  - 验证：返回指定日期范围内的新员工列表

### ✅ 离职员工报表
- [ ] GET /api/reports/resigned-employees?startDate=2024-01-01&endDate=2024-12-31&pageNum=1&pageSize=10
  - 验证：返回指定日期范围内的离职员工列表

### ✅ 调岗报表
- [ ] GET /api/reports/job-transfers?startDate=2024-01-01&endDate=2024-12-31&pageNum=1&pageSize=10
  - 验证：返回指定日期范围内的调岗记录列表

### 前端测试
- [ ] 新员工报表Tab正常显示
- [ ] 日期范围选择器正常工作
- [ ] 查询按钮触发查询
- [ ] 离职员工报表Tab正常显示
- [ ] 调岗报表Tab正常显示
- [ ] 所有报表支持分页

---

## 综合测试场景

### 场景1：完整员工生命周期
1. [ ] 创建部门A和职位X
2. [ ] 新增员工，分配到部门A、职位X，状态为"试用期"
3. [ ] 为该员工创建试用期记录
4. [ ] 更新试用期结果为"通过"，员工状态自动更新为"在职"
5. [ ] 创建调岗记录，将员工调到部门B、职位Y
6. [ ] 验证员工当前部门/职位已更新
7. [ ] 处理员工离职
8. [ ] 验证员工状态已更新为"已离职"

### 场景2：数据关联验证
1. [ ] 删除有员工的部门（应该失败或提示）
2. [ ] 删除有员工的职位（应该失败或提示）
3. [ ] 删除员工后，相关试用期、调岗、离职记录应级联删除

### 场景3：分页功能
1. [ ] 员工列表分页正常
2. [ ] 试用期列表分页正常
3. [ ] 调岗列表分页正常
4. [ ] 离职列表分页正常
5. [ ] 报表分页正常

---

## 常见问题检查

### 后端问题
- [ ] 所有API返回统一格式（Result包装）
- [ ] 参数验证正常工作（空值、格式错误）
- [ ] 异常处理正常（返回友好错误信息）
- [ ] 事务管理正常（多表操作要么全部成功要么全部失败）

### 前端问题
- [ ] 表单验证正常工作
- [ ] 错误提示友好
- [ ] 加载状态显示正常
- [ ] 下拉选择联动正常（员工选择部门/职位）
- [ ] 日期选择器格式正确

### 数据库问题
- [ ] 外键约束正常工作
- [ ] 级联删除正常工作
- [ ] 时间字段自动更新（create_time, update_time）

---

## 测试工具

可以使用以下工具进行API测试：
1. Postman
2. curl命令
3. 浏览器开发者工具（Network面板）
4. 前端页面直接操作

## 测试结果记录

测试日期：___________
测试人员：___________

| 模块 | 功能 | 状态 | 备注 |
|------|------|------|------|
| 部门管理 | 查询 | ⬜ | |
| 部门管理 | 新增 | ⬜ | |
| 部门管理 | 更新 | ⬜ | |
| 部门管理 | 删除 | ⬜ | |
| ... | ... | ... | ... |

