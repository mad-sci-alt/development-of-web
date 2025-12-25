# PowerShell API测试脚本
# 使用方法：.\test-api.ps1

$baseUrl = "http://localhost:8080/api"

Write-Host "=== Personnel Management System API 测试 ===" -ForegroundColor Green
Write-Host ""

# 测试1: 获取所有部门
Write-Host "1. 测试获取所有部门..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/departments" -Method Get
    Write-Host "✓ 成功获取部门列表，共 $($response.data.Count) 条记录" -ForegroundColor Green
    Write-Host "  前3条记录：" -ForegroundColor Gray
    $response.data | Select-Object -First 3 | Format-Table id, name, parentId
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试2: 新增部门
Write-Host "2. 测试新增部门..." -ForegroundColor Yellow
try {
    $newDept = @{
        name = "测试部门_$(Get-Date -Format 'yyyyMMddHHmmss')"
        parentId = 1
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Uri "$baseUrl/departments" -Method Post -Body $newDept -ContentType "application/json"
    Write-Host "✓ 成功新增部门" -ForegroundColor Green
    $newDeptId = ($newDept | ConvertFrom-Json).name
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试3: 获取所有职位
Write-Host "3. 测试获取所有职位..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/positions" -Method Get
    Write-Host "✓ 成功获取职位列表，共 $($response.data.Count) 条记录" -ForegroundColor Green
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试4: 新增职位
Write-Host "4. 测试新增职位..." -ForegroundColor Yellow
try {
    $newPos = @{
        name = "测试职位_$(Get-Date -Format 'yyyyMMddHHmmss')"
        level = "Senior"
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Uri "$baseUrl/positions" -Method Post -Body $newPos -ContentType "application/json"
    Write-Host "✓ 成功新增职位" -ForegroundColor Green
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试5: 获取员工列表（分页）
Write-Host "5. 测试获取员工列表（分页）..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/employees?pageNum=1&pageSize=10" -Method Get
    Write-Host "✓ 成功获取员工列表" -ForegroundColor Green
    Write-Host "  总数: $($response.data.total), 当前页: $($response.data.list.Count) 条" -ForegroundColor Gray
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试6: 新增员工
Write-Host "6. 测试新增员工..." -ForegroundColor Yellow
try {
    $newEmployee = @{
        name = "测试员工_$(Get-Date -Format 'HHmmss')"
        gender = "Male"
        phone = "13800138000"
        deptId = 3
        positionId = 4
        status = "Probation"
        joinDate = "2024-01-01"
    } | ConvertTo-Json
    
    $response = Invoke-RestMethod -Uri "$baseUrl/employees" -Method Post -Body $newEmployee -ContentType "application/json"
    Write-Host "✓ 成功新增员工" -ForegroundColor Green
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试7: 获取试用期列表
Write-Host "7. 测试获取试用期列表..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/probations?pageNum=1&pageSize=10" -Method Get
    Write-Host "✓ 成功获取试用期列表" -ForegroundColor Green
    Write-Host "  总数: $($response.data.total)" -ForegroundColor Gray
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试8: 获取调岗列表
Write-Host "8. 测试获取调岗列表..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/job-transfers?pageNum=1&pageSize=10" -Method Get
    Write-Host "✓ 成功获取调岗列表" -ForegroundColor Green
    Write-Host "  总数: $($response.data.total)" -ForegroundColor Gray
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试9: 获取离职列表
Write-Host "9. 测试获取离职列表..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/resignations?pageNum=1&pageSize=10" -Method Get
    Write-Host "✓ 成功获取离职列表" -ForegroundColor Green
    Write-Host "  总数: $($response.data.total)" -ForegroundColor Gray
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

# 测试10: 获取报表
Write-Host "10. 测试获取新员工报表..." -ForegroundColor Yellow
try {
    $startDate = "2024-01-01"
    $endDate = "2024-12-31"
    $response = Invoke-RestMethod -Uri "$baseUrl/reports/new-employees?startDate=$startDate&endDate=$endDate&pageNum=1&pageSize=10" -Method Get
    Write-Host "✓ 成功获取新员工报表" -ForegroundColor Green
    Write-Host "  总数: $($response.data.total)" -ForegroundColor Gray
} catch {
    Write-Host "✗ 失败: $_" -ForegroundColor Red
}
Write-Host ""

Write-Host "=== 测试完成 ===" -ForegroundColor Green
Write-Host ""
Write-Host "提示：请在前端页面手动测试以下功能：" -ForegroundColor Cyan
Write-Host "  1. 部门/职位的编辑和删除功能" -ForegroundColor Cyan
Write-Host "  2. 员工的编辑和删除功能" -ForegroundColor Cyan
Write-Host "  3. 调岗功能（验证员工信息自动更新）" -ForegroundColor Cyan
Write-Host "  4. 离职功能（验证员工状态自动更新）" -ForegroundColor Cyan
Write-Host "  5. 报表的日期范围查询功能" -ForegroundColor Cyan

