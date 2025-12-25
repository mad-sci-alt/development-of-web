<template>
  <div class="resignation-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>离职记录</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            处理离职
          </el-button>
        </div>
      </template>
      
      <el-table :data="resignationList" border stripe v-loading="loading">
        <el-table-column prop="employeeName" label="员工姓名" />
        <el-table-column prop="deptName" label="部门" />
        <el-table-column prop="positionName" label="职位" />
        <el-table-column prop="resignDate" label="离职日期" width="120" />
        <el-table-column prop="reason" label="离职原因" show-overflow-tooltip />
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
      title="处理离职"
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
        <el-form-item label="离职日期" prop="resignDate">
          <el-date-picker
            v-model="form.resignDate"
            type="date"
            placeholder="选择离职日期"
            style="width: 100%"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="离职原因" prop="reason">
          <el-input v-model="form.reason" type="textarea" :rows="4" placeholder="请输入离职原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
    
    <el-dialog
      v-model="viewDialogVisible"
      title="离职详情"
      width="600px"
    >
      <el-descriptions :column="2" border>
        <el-descriptions-item label="员工姓名">{{ viewData.employeeName }}</el-descriptions-item>
        <el-descriptions-item label="离职日期">{{ viewData.resignDate }}</el-descriptions-item>
        <el-descriptions-item label="部门">{{ viewData.deptName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="职位">{{ viewData.positionName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="离职原因" :span="2">{{ viewData.reason || '-' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { resignationApi } from '@/api/resignation'
import { employeeApi } from '@/api/employee'

const loading = ref(false)
const resignationList = ref([])
const employeeList = ref([])
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const viewDialogVisible = ref(false)
const formRef = ref(null)
const form = ref({
  employeeId: null,
  resignDate: '',
  reason: ''
})

const viewData = ref({})

const rules = {
  employeeId: [{ required: true, message: '请选择员工', trigger: 'change' }],
  resignDate: [{ required: true, message: '请选择离职日期', trigger: 'change' }]
}

const loadEmployees = async () => {
  try {
    const res = await employeeApi.getList({ pageNum: 1, pageSize: 1000 })
    employeeList.value = res.data.list || []
  } catch (error) {
    console.error('加载员工失败', error)
  }
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await resignationApi.getList({
      pageNum: pageNum.value,
      pageSize: pageSize.value
    })
    resignationList.value = res.data.list || []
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
    resignDate: '',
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
    await resignationApi.process(form.value)
    ElMessage.success('离职处理成功，员工状态已更新为已离职')
    dialogVisible.value = false
    loadData()
  } catch (error) {
    ElMessage.error('操作失败')
  }
}

onMounted(() => {
  loadEmployees()
  loadData()
})
</script>

<style scoped>
.resignation-container {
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

