<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { apiService } from '../services/api'

const router = useRouter()
const orders = ref([])
const loading = ref(false)

// 模拟订单数据
const mockOrders = [
  {
    id: '1001',
    status: 1,
    orderDate: new Date(Date.now() - 86400000).toISOString(), // 昨天
    totalAmount: 22998,
    orderItems: [
      { id: 1, goodsname: 'iPhone 15 Pro', price: 9999, quantity: 1 },
      { id: 2, goodsname: 'MacBook Air M3', price: 12999, quantity: 1 }
    ]
  },
  {
    id: '1002',
    status: 2,
    orderDate: new Date(Date.now() - 172800000).toISOString(), // 前天
    totalAmount: 1899,
    orderItems: [
      { id: 3, goodsname: 'AirPods Pro 2', price: 1899, quantity: 1 }
    ]
  }
]

const fetchOrders = async () => {
  loading.value = true
  try {
    const data = await apiService.order.list()
    orders.value = data
  } catch (error) {
    console.error('Failed to fetch orders:', error)
    ElMessage.warning('无法连接到服务器，显示模拟订单数据')
    orders.value = mockOrders
  } finally {
    loading.value = false
  }
}

const viewOrderDetail = (orderId) => {
  router.push(`/order/detail/${orderId}`)
}

onMounted(() => {
  fetchOrders()
})
</script>

<template>
  <div class="apple-container apple-section">
    <h2 class="apple-section-title">我的订单</h2>
    
    <div v-if="orders.length === 0" class="apple-empty-state">
      <h3>您还没有订单</h3>
      <p>快去选购心仪的商品吧</p>
      <router-link to="/" class="apple-button" style="margin-top: 16px;">去购物</router-link>
    </div>
    
    <div v-else style="display: flex; flex-direction: column; gap: 24px;">
      <div class="apple-card" v-for="order in orders" :key="order.id">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; padding-bottom: 16px; border-bottom: 1px solid rgba(0, 0, 0, 0.1);">
          <div>
            <span style="font-size: 14px; color: #86868b;">订单编号：</span>
            <span style="font-weight: 600;">{{ order.id }}</span>
            <span style="margin: 0 12px; color: #86868b;">|</span>
            <span style="font-size: 14px; color: #86868b;">{{ new Date(order.orderDate).toLocaleString() }}</span>
          </div>
          <div>
            <span style="font-size: 14px; color: #86868b; margin-right: 8px;">状态：</span>
            <span v-if="order.status == 0" class="apple-badge apple-badge-warning">待付款</span>
            <span v-if="order.status == 1" class="apple-badge apple-badge-success">已发货</span>
            <span v-if="order.status == 2" class="apple-badge apple-badge-info">已完成</span>
          </div>
        </div>
        
        <table class="apple-table" style="margin-bottom: 16px;">
          <thead>
            <tr>
              <th>商品</th>
              <th>数量</th>
              <th>单价</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="item in order.orderItems" :key="item.id">
              <td>{{ item.goodsname }}</td>
              <td>{{ item.quantity }}</td>
              <td>?{{ item.price }}</td>
            </tr>
          </tbody>
        </table>
        
        <div style="display: flex; justify-content: space-between; align-items: center; margin-top: 16px;">
          <div style="text-align: right; flex: 1;">
            <span style="font-size: 14px; color: #86868b; margin-right: 8px;">订单总额：</span>
            <span style="font-size: 21px; font-weight: 600; color: #0071e3;">?{{ order.totalAmount }}</span>
          </div>
          <button class="apple-button apple-button-secondary" @click="viewOrderDetail(order.id)">查看详情</button>
        </div>
      </div>
    </div>
  </div>
</template>