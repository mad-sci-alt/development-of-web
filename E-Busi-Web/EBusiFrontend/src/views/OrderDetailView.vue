<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { apiService } from '../services/api'

const route = useRoute()
const router = useRouter()
const order = ref(null)
const loading = ref(true)

// 模拟订单数据
const mockOrder = {
  id: route.params.id || '1001',
  status: 1,
  orderDate: new Date().toISOString(),
  totalAmount: 22998,
  orderItems: [
    {
      id: 1,
      goodsname: 'iPhone 15 Pro',
      price: 9999,
      quantity: 1,
      image: 'https://via.placeholder.com/280x200/0071e3/ffffff?text=iPhone+15+Pro'
    },
    {
      id: 2,
      goodsname: 'MacBook Air M3',
      price: 12999,
      quantity: 1,
      image: 'https://via.placeholder.com/280x200/0071e3/ffffff?text=MacBook+Air+M3'
    }
  ]
}

const fetchOrderDetail = async () => {
  try {
    const orderId = route.params.id
    const data = await apiService.order.detail(orderId)
    order.value = data
    loading.value = false
  } catch (error) {
    console.error('Failed to fetch order detail:', error)
    ElMessage.warning('无法连接到服务器，显示模拟订单数据')
    order.value = mockOrder
    loading.value = false
  }
}

const goBackToOrders = () => {
  router.push('/order/myOrders')
}

onMounted(() => {
  fetchOrderDetail()
})
</script>

<template>
  <div class="apple-container apple-section">
    <h2 class="apple-section-title">订单详情</h2>
    
    <el-loading v-if="loading" text="加载中..." />
    
    <div v-else-if="!order" style="text-align: center; padding: 60px 20px;">
      <el-empty description="订单不存在" />
      <p style="margin-top: 16px; color: #86868b;">您请求的订单不存在或已被删除。</p>
      <el-button type="primary" @click="goBackToOrders" style="margin-top: 24px;">返回订单列表</el-button>
    </div>
    
    <el-card v-else shadow="hover" style="margin-top: 20px;">
      <div style="margin-bottom: 32px; padding-bottom: 24px; border-bottom: 1px solid rgba(0, 0, 0, 0.1);">
        <div style="display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 16px;">
          <div>
            <span style="font-size: 14px; color: #86868b;">订单号：</span>
            <span style="font-size: 24px; font-weight: 600;">#{{ order.id }}</span>
          </div>
          <div>
            <el-tag v-if="order.status == 0" type="warning">未支付</el-tag>
            <el-tag v-else-if="order.status == 1" type="success">已支付</el-tag>
            <el-tag v-else type="info">已完成</el-tag>
          </div>
        </div>
        <div style="margin-top: 16px;">
          <span style="font-size: 14px; color: #86868b;">下单时间：</span>
          <span style="font-size: 14px;">{{ new Date(order.orderDate).toLocaleString() }}</span>
        </div>
      </div>
      
      <h3 style="font-size: 21px; font-weight: 600; margin-bottom: 24px; letter-spacing: -0.01em;">商品清单</h3>
      
      <el-table :data="order.orderItems" style="margin-bottom: 24px;">
        <el-table-column label="图片" width="100">
          <template #default="scope">
            <el-image v-if="scope.row.image" :src="scope.row.image" style="height: 60px; width: 60px; object-fit: cover; border-radius: 8px;">
              <template #error>
                <div style="color: #86868b; font-size: 12px;">无图片</div>
              </template>
            </el-image>
            <div v-else style="color: #86868b; font-size: 12px;">无图片</div>
          </template>
        </el-table-column>
        <el-table-column prop="goodsname" label="商品名称" show-overflow-tooltip />
        <el-table-column prop="price" label="单价" formatter="(row) => `¥${row.price}`" />
        <el-table-column prop="quantity" label="数量" />
        <el-table-column label="小计" formatter="(row) => `¥${(row.price * row.quantity).toFixed(2)}`" />
        <el-table-column label="订单总额" prop="totalAmount" fixed="right" width="180">
          <template #default="scope">
            <span v-if="scope.$index === order.orderItems.length - 1" style="font-weight: 600; font-size: 17px; color: #0071e3;">¥{{ order.totalAmount }}</span>
          </template>
        </el-table-column>
      </el-table>
      
      <div style="text-align: right; margin-top: 32px; padding-top: 24px; border-top: 1px solid rgba(0, 0, 0, 0.1);">
        <el-button type="default" @click="goBackToOrders">返回订单列表</el-button>
      </div>
    </el-card>
  </div>
</template>