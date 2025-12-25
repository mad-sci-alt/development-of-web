<template>
  <div class="report-container">
    <el-card>
      <template #header>
        <span>报表管理</span>
      </template>
      
      <el-tabs v-model="activeTab" @tab-change="handleTabChange">
        <el-tab-pane label="新员工报表" name="new">
          <div class="filter-bar">
            <el-date-picker
              v-model="newEmployeeDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
              @change="loadNewEmployeeReport"
            />
            <el-button type="primary" @click="loadNewEmployeeReport">查询</el-button>
          </div>
          <el-table :data="newEmployeeList" border stripe v-loading="loading">
            <el-table-column prop="name" label="姓名" />
            <el-table-column prop="gender" label="性别" width="80" />
            <el-table-column prop="phone" label="电话" />
            <el-table-column prop="deptName" label="部门" />
            <el-table-column prop="positionName" label="职位" />
            <el-table-column prop="joinDate" label="入职日期" width="120" />
          </el-table>
          <div class="pagination">
            <el-pagination
              v-model:current-page="newEmployeePageNum"
              v-model:page-size="newEmployeePageSize"
              :page-sizes="[10, 20, 50, 100]"
              :total="newEmployeeTotal"
              layout="total, sizes, prev, pager, next, jumper"
              @size-change="loadNewEmployeeReport"
              @current-change="loadNewEmployeeReport"
            />
          </div>
        </el-tab-pane>
        
        <el-tab-pane label="离职员工报表" name="resigned">
          <div class="filter-bar">
            <el-date-picker
              v-model="resignedEmployeeDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
              @change="loadResignedEmployeeReport"
            />
            <el-button type="primary" @click="loadResignedEmployeeReport">查询</el-button>
          </div>
          <el-table :data="resignedEmployeeList" border stripe v-loading="loading">
            <el-table-column prop="employeeName" label="员工姓名" />
            <el-table-column prop="deptName" label="部门" />
            <el-table-column prop="positionName" label="职位" />
            <el-table-column prop="resignDate" label="离职日期" width="120" />
            <el-table-column prop="reason" label="离职原因" show-overflow-tooltip />
          </el-table>
          <div class="pagination">
            <el-pagination
              v-model:current-page="resignedEmployeePageNum"
              v-model:page-size="resignedEmployeePageSize"
              :page-sizes="[10, 20, 50, 100]"
              :total="resignedEmployeeTotal"
              layout="total, sizes, prev, pager, next, jumper"
              @size-change="loadResignedEmployeeReport"
              @current-change="loadResignedEmployeeReport"
            />
          </div>
        </el-tab-pane>
        
        <el-tab-pane label="调岗报表" name="transfer">
          <div class="filter-bar">
            <el-date-picker
              v-model="transferDateRange"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              value-format="YYYY-MM-DD"
              @change="loadTransferReport"
            />
            <el-button type="primary" @click="loadTransferReport">查询</el-button>
          </div>
          <el-table :data="transferList" border stripe v-loading="loading">
            <el-table-column prop="employeeName" label="员工姓名" />
            <el-table-column prop="oldDeptName" label="原部门" />
            <el-table-column prop="newDeptName" label="新部门" />
            <el-table-column prop="oldPosName" label="原职位" />
            <el-table-column prop="newPosName" label="新职位" />
            <el-table-column prop="transferDate" label="调岗日期" width="120" />
            <el-table-column prop="reason" label="调岗原因" show-overflow-tooltip />
          </el-table>
          <div class="pagination">
            <el-pagination
              v-model:current-page="transferPageNum"
              v-model:page-size="transferPageSize"
              :page-sizes="[10, 20, 50, 100]"
              :total="transferTotal"
              layout="total, sizes, prev, pager, next, jumper"
              @size-change="loadTransferReport"
              @current-change="loadTransferReport"
            />
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { reportApi } from '@/api/report'

const activeTab = ref('new')
const loading = ref(false)

// New Employee Report
const newEmployeeList = ref([])
const newEmployeeDateRange = ref([])
const newEmployeePageNum = ref(1)
const newEmployeePageSize = ref(10)
const newEmployeeTotal = ref(0)

// Resigned Employee Report
const resignedEmployeeList = ref([])
const resignedEmployeeDateRange = ref([])
const resignedEmployeePageNum = ref(1)
const resignedEmployeePageSize = ref(10)
const resignedEmployeeTotal = ref(0)

// Transfer Report
const transferList = ref([])
const transferDateRange = ref([])
const transferPageNum = ref(1)
const transferPageSize = ref(10)
const transferTotal = ref(0)

const loadNewEmployeeReport = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: newEmployeePageNum.value,
      pageSize: newEmployeePageSize.value
    }
    if (newEmployeeDateRange.value && newEmployeeDateRange.value.length === 2) {
      params.startDate = newEmployeeDateRange.value[0]
      params.endDate = newEmployeeDateRange.value[1]
    }
    const res = await reportApi.getNewEmployees(params)
    newEmployeeList.value = res.data.list || []
    newEmployeeTotal.value = res.data.total || 0
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const loadResignedEmployeeReport = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: resignedEmployeePageNum.value,
      pageSize: resignedEmployeePageSize.value
    }
    if (resignedEmployeeDateRange.value && resignedEmployeeDateRange.value.length === 2) {
      params.startDate = resignedEmployeeDateRange.value[0]
      params.endDate = resignedEmployeeDateRange.value[1]
    }
    const res = await reportApi.getResignedEmployees(params)
    resignedEmployeeList.value = res.data.list || []
    resignedEmployeeTotal.value = res.data.total || 0
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const loadTransferReport = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: transferPageNum.value,
      pageSize: transferPageSize.value
    }
    if (transferDateRange.value && transferDateRange.value.length === 2) {
      params.startDate = transferDateRange.value[0]
      params.endDate = transferDateRange.value[1]
    }
    const res = await reportApi.getJobTransfers(params)
    transferList.value = res.data.list || []
    transferTotal.value = res.data.total || 0
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const handleTabChange = (tabName) => {
  if (tabName === 'new') {
    loadNewEmployeeReport()
  } else if (tabName === 'resigned') {
    loadResignedEmployeeReport()
  } else if (tabName === 'transfer') {
    loadTransferReport()
  }
}

onMounted(() => {
  loadNewEmployeeReport()
})
</script>

<style scoped>
.report-container {
  padding: 0;
}

.filter-bar {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>

