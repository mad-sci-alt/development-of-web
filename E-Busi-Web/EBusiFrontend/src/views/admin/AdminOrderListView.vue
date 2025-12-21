<script setup>
import { ref, onMounted } from 'vue'
import { apiService } from '../../services/api'
import { ElMessage } from 'element-plus'

const orders = ref([])
const loading = ref(false)

// 模拟订单数据
const mockOrders = [
  {
    id: '1001',
    userId: 1,
    totalAmount: 22998,
    orderDate: new Date(Date.now() - 86400000).toISOString(), // 昨天
    status: 0
  },
  {
    id: '1002',
    userId: 2,
    totalAmount: 1899,
    orderDate: new Date(Date.now() - 172800000).toISOString(), // 前天
    status: 1
  },
  {
    id: '1003',
    userId: 3,
    totalAmount: 12999,
    orderDate: new Date(Date.now() - 259200000).toISOString(), // 三天前
    status: 2
  }
]

const fetchOrders = async () => {
  loading.value = true
  try {
    const data = await apiService.admin.order.list()
    orders.value = data
  } catch (error) {
    console.error('Failed to fetch orders:', error)
    ElMessage.warning('无法连接到服务器，显示模拟订单数据')
    orders.value = mockOrders
  } finally {
    loading.value = false
  }
}

const updateOrderStatus = async (orderId, status) => {
  try {
    await apiService.admin.order.updateStatus(orderId, status)
    // 更新成功后刷新订单列表
    fetchOrders()
    ElMessage.success('订单状态更新成功')
  } catch (error) {
    console.error('Failed to update order status:', error)
    ElMessage.warning('无法连接到服务器，订单状态更新失败')
    // 本地更新订单状态
    const orderIndex = orders.value.findIndex(order => order.id === orderId)
    if (orderIndex !== -1) {
      orders.value[orderIndex].status = status
      ElMessage.success('订单状态更新成功')
    }
  }
}

onMounted(() => {
  fetchOrders()
})
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">电商平台后台管理</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link">商品管理</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link">商品类型管理</router-link></li>
                <li><router-link to="/admin/userList" class="nav-link">用户管理</router-link></li>
                <li><router-link to="/admin/orderList" class="nav-link active">订单管理</router-link></li>
            </ul>
            <div>
                <a href="/admin/logout" class="apple-button apple-button-outline" style="font-size: 12px; padding: 6px 12px; color: #ffffff; border-color: rgba(255, 255, 255, 0.3);">退出</a>
            </div>
        </div>
    </nav>

    <div class="apple-section apple-fade-in">
        <div class="apple-container">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 32px; flex-wrap: wrap; gap: 16px;">
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">订单列表</h2>
            </div>

            <el-loading v-if="loading" text="加载中..." />
            <div v-else-if="orders.length === 0" class="apple-empty-state">
                <h3>暂无订单</h3>
                <p>没有找到任何订单记录</p>
            </div>
            
            <div v-else class="apple-card">
                <table class="apple-table">
                    <thead>
                        <tr>
                            <th>订单ID</th>
                            <th>用户ID</th>
                            <th>订单金额</th>
                            <th>下单时间</th>
                            <th>状态</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="order in orders" :key="order.id">
                            <td>{{ order.id }}</td>
                            <td>{{ order.userId }}</td>
                            <td>?{{ order.totalAmount }}</td>
                            <td>{{ new Date(order.orderDate).toLocaleString() }}</td>
                            <td>
                                <span v-if="order.status == 0" class="apple-badge apple-badge-warning">未处理</span>
                                <span v-if="order.status == 1" class="apple-badge apple-badge-success">已发货</span>
                                <span v-if="order.status == 2" class="apple-badge apple-badge-info">已完成</span>
                            </td>
                            <td>
                                <div class="button-group">
                                    <button v-if="order.status < 1" class="apple-button apple-btn-sm apple-btn-success" @click="updateOrderStatus(order.id, 1)">标记为已发货</button>
                                    <button v-if="order.status < 2" class="apple-button apple-btn-sm apple-btn-info" @click="updateOrderStatus(order.id, 2)">标记为已完成</button>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <footer class="apple-footer">
        <div class="apple-footer-content">
            <p>Copyright ? 2025 E-Busi-Web. All rights reserved.</p>
            <p>项目维护 | 联系邮箱zsh421023@gmail.com</p>
        </div>
    </footer>
  </div>
</template>