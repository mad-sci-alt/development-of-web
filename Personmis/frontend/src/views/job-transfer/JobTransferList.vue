<template>
  <div class="transfer-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>调岗记录</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增调岗记录
          </el-button>
        </div>
      </template>
      
      <el-table :data="transferList" border stripe v-loading="loading">
        <el-table-column prop="employeeName" label="员工姓名" />
        <el-table-column prop="oldDeptName" label="原部门" />
        <el-table-column prop="newDeptName" label="新部门" />
        <el-table-column prop="oldPosName" label="原职位" />
        <el-table-column prop="newPosName" label="新职位" />
        <el-table-column prop="transferDate" label="调岗日期" width="120" />
        <el-table-column prop="reason" label="调岗原因" show-overflow-tooltip />
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleView(row)">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <div class="pagination">
        <el-pagination
          v-model:current-page="pageNum"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="loadData"
          @current-change="loadData"
        />
      </div>
    </el-card>
    
    <el-dialog
      v-model="dialogVisible"
      title="新增调岗记录"
      width="600px"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="员工" prop="employeeId">
          <el-select v-model="form.employeeId" placeholder="请选择员工" style="width: 100%" filterable>
            <el-option
              v-for="emp in employeeList"
              :key="emp.id"
              :label="emp.name"
              :value="emp.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="新部门" prop="newDept">
          <el-select v-model="form.newDept" placeholder="请选择新部门" style="width: 100%" filterable>
            <el-option
              v-for="dept in departmentList"
              :key="dept.id"
              :label="dept.name"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="新职位" prop="newPos">
          <el-select v-model="form.newPos" placeholder="请选择新职位" style="width: 100%" filterable>
            <el-option
              v-for="pos in positionList"
              :key="pos.id"
              :label="pos.name"
              :value="pos.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="调岗日期" prop="transferDate">
          <el-date-picker
            v-model="form.transferDate"
            type="date"
            placeholder="选择调岗日期"
            style="width: 100%"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="调岗原因" prop="reason">
          <el-input v-model="form.reason" type="textarea" :rows="3" placeholder="请输入调岗原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <el-dialog
      v-model="viewDialogVisible"
      title="调岗详情"
      width="600px"
    >
      <el-descriptions :column="2" border>
        <el-descriptions-item label="员工姓名">{{ viewData.employeeName }}</el-descriptions-item>
        <el-descriptions-item label="调岗日期">{{ viewData.transferDate }}</el-descriptions-item>
        <el-descriptions-item label="原部门">{{ viewData.oldDeptName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="新部门">{{ viewData.newDeptName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="原职位">{{ viewData.oldPosName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="新职位">{{ viewData.newPosName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="调岗原因" :span="2">{{ viewData.reason || '-' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { jobTransferApi } from '@/api/jobTransfer'
import { employeeApi } from '@/api/employee'
import { departmentApi } from '@/api/department'
import { positionApi } from '@/api/position'

const loading = ref(false)
const transferList = ref([])
const employeeList = ref([])
const departmentList = ref([])
const positionList = ref([])
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const viewDialogVisible = ref(false)
const formRef = ref(null)
const form = ref({
  employeeId: null,
  newDept: null,
  newPos: null,
  transferDate: '',
  reason: ''
})

const viewData = ref({})

const rules = {
  employeeId: [{ required: true, message: '请选择员工', trigger: 'change' }],
  newDept: [{ required: true, message: '请选择新部门', trigger: 'change' }],
  newPos: [{ required: true, message: '请选择新职位', trigger: 'change' }],
  transferDate: [{ required: true, message: '请选择调岗日期', trigger: 'change' }]
}

const loadEmployees = async () => {
  try {
    const res = await employeeApi.getList({ pageNum: 1, pageSize: 1000 })
    employeeList.value = res.data.list || []
  } catch (error) {
    console.error('加载员工失败', error)
  }
}

const loadDepartments = async () => {
  try {
    const res = await departmentApi.getAll()
    departmentList.value = res.data || []
  } catch (error) {
    console.error('加载部门失败', error)
  }
}

const loadPositions = async () => {
  try {
    const res = await positionApi.getAll()
    positionList.value = res.data || []
  } catch (error) {
    console.error('加载职位失败', error)
  }
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await jobTransferApi.getList({
      pageNum: pageNum.value,
      pageSize: pageSize.value
    })
    transferList.value = res.data.list || []
    total.value = res.data.total || 0
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  form.value = {
    employeeId: null,
    newDept: null,
    newPos: null,
    transferDate: '',
    reason: ''
  }
  dialogVisible.value = true
}

const handleView = (row) => {
  viewData.value = { ...row }
  viewDialogVisible.value = true
}

const handleSubmit = async () => {
  await formRef.value.validate()
  try {
    await jobTransferApi.add(form.value)
    ElMessage.success('调岗记录创建成功，员工信息已更新')
    dialogVisible.value = false
    loadData()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

onMounted(() => {
  loadEmployees()
  loadDepartments()
  loadPositions()
  loadData()
})
</script>

<style scoped>
.transfer-container {
  padding: 0;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>

