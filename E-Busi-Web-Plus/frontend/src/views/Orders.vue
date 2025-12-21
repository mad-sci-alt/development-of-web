<template>
  <div class="orders-page">
    <Header />
    <div class="apple-section">
      <div class="apple-container">
        <h1 class="apple-title">我的订单</h1>
        <div class="orders-list" v-if="orders.length > 0">
          <div v-for="order in orders" :key="order.id" class="order-card apple-card">
            <div class="order-header">
              <div class="order-info">
                <span class="order-no">订单号: {{ order.orderNo }}</span>
                <span class="order-date">{{ formatDate(order.createTime) }}</span>
              </div>
              <el-tag :type="getStatusType(order.status)">
                {{ getStatusText(order.status) }}
              </el-tag>
            </div>
            <div class="order-details">
              <p>收货人: {{ order.receiver }}</p>
              <p>联系电话: {{ order.phone }}</p>
              <p>收货地址: {{ order.address }}</p>
              <p class="order-total">总金额: ¥{{ order.totalAmount }}</p>
            </div>
            <div class="order-actions" v-if="order.status === 0">
              <el-button type="primary" @click="payOrder(order.id)">立即支付</el-button>
            </div>
          </div>
        </div>
        <el-empty v-else description="暂无订单" />
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { getOrders, payOrder as payOrderApi } from '../api/order'

export default {
  name: 'Orders',
  components: {
    Header
  },
  setup() {
    const orders = ref([])
    
    const loadOrders = async () => {
      try {
        const data = await getOrders()
        orders.value = data || []
      } catch (error) {
        console.error('加载订单失败:', error)
      }
    }
    
    const payOrder = async (id) => {
      try {
        await payOrderApi(id)
        ElMessage.success('支付成功')
        loadOrders()
      } catch (error) {
        ElMessage.error('支付失败')
      }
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
      payOrder,
      formatDate,
      getStatusText,
      getStatusType
    }
  }
}
</script>

<style scoped>
.orders-page {
  min-height: 100vh;
}

.orders-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
  margin-top: 40px;
}

.order-card {
  padding: 30px;
}

.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 20px;
  border-bottom: 1px solid #e5e5e7;
}

.order-info {
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.order-no {
  font-size: 16px;
  font-weight: 500;
  color: #1d1d1f;
}

.order-date {
  font-size: 14px;
  color: #86868b;
}

.order-details {
  margin-bottom: 20px;
}

.order-details p {
  margin-bottom: 10px;
  color: #86868b;
}

.order-total {
  font-size: 20px;
  font-weight: 600;
  color: #0071e3;
  margin-top: 15px;
}

.order-actions {
  text-align: right;
}
</style>

