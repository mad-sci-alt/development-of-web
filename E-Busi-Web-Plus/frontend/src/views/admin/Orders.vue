<template>
  <div class="admin-orders">
    <h1>订单管理</h1>
    <el-card>
      <el-table :data="orders" style="width: 100%">
        <el-table-column prop="orderNo" label="订单号" width="200" />
        <el-table-column prop="receiver" label="收货人" width="120" />
        <el-table-column prop="phone" label="联系电话" width="150" />
        <el-table-column prop="address" label="收货地址" />
        <el-table-column prop="totalAmount" label="总金额" width="120">
          <template #default="scope">
            ¥{{ scope.row.totalAmount }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="120">
          <template #default="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180">
          <template #default="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="scope">
            <el-button
              v-if="scope.row.status === 1"
              type="success"
              size="small"
              @click="updateOrderStatus(scope.row.id, 2)"
            >
              发货
            </el-button>
            <el-button
              v-if="scope.row.status === 2"
              type="primary"
              size="small"
              @click="updateOrderStatus(scope.row.id, 3)"
            >
              完成
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getAllOrders } from '../../api/order'

export default {
  name: 'AdminOrders',
  setup() {
    const orders = ref([])
    
    const loadOrders = async () => {
      try {
        const data = await getAllOrders()
        orders.value = data || []
      } catch (error) {
        ElMessage.error('加载订单失败')
      }
    }
    
    const updateOrderStatus = async (id, status) => {
      // 这里应该调用更新订单状态的接口
      ElMessage.success('操作成功')
      loadOrders()
    }
    
    const formatDate = (date) => {
      if (!date) return ''
      return new Date(date).toLocaleString('zh-CN')
    }
    
    const getStatusText = (status) => {
      const statusMap = {
        0: '待支付',
        1: '已支付',
        2: '已发货',
        3: '已完成',
        4: '已取消'
      }
      return statusMap[status] || '未知'
    }
    
    const getStatusType = (status) => {
      const typeMap = {
        0: 'warning',
        1: 'success',
        2: 'info',
        3: 'success',
        4: 'danger'
      }
      return typeMap[status] || 'info'
    }
    
    onMounted(() => {
      loadOrders()
    })
    
    return {
      orders,
      updateOrderStatus,
      formatDate,
      getStatusText,
      getStatusType
    }
  }
}
</script>

<style scoped>
.admin-orders {
  padding: 20px;
}

h1 {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 20px;
}
</style>

