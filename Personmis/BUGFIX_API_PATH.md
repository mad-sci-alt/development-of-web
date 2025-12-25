# API路径问题修复说明

## 问题描述

错误信息：
```
No static resource api/reports/new-employees
No static resource api/departments
```

**原因**：
- 前端请求路径：`/api/departments`
- Controller路径：`/departments`
- Spring Boot找不到匹配的Controller，尝试作为静态资源处理，导致404错误

## 解决方案

已将所有Controller的`@RequestMapping`路径添加`/api`前缀：

### 修复前
```java
@RestController
@RequestMapping("/departments")
public class DepartmentController { ... }
```

### 修复后
```java
@RestController
@RequestMapping("/api/departments")
public class DepartmentController { ... }
```

## 已修复的Controller

1. ✅ `DepartmentController` - `/api/departments`
2. ✅ `PositionController` - `/api/positions`
3. ✅ `EmployeeController` - `/api/employees`
4. ✅ `ProbationController` - `/api/probations`
5. ✅ `JobTransferController` - `/api/job-transfers`
6. ✅ `ResignationController` - `/api/resignations`
7. ✅ `ReportController` - `/api/reports`

## 验证

重启后端服务后，所有API请求应该能正常工作：

```bash
# 测试部门API
curl http://localhost:8080/api/departments

# 测试报表API
curl http://localhost:8080/api/reports/new-employees?pageNum=1&pageSize=10
```

## 注意事项

- 前端代码无需修改（前端已经使用`/api`前缀）
- 需要重启Spring Boot应用使更改生效
- 确保前端代理配置正确（vite.config.js中的proxy配置）

