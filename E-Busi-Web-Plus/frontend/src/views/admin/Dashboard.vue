<template>
  <div class="dashboard">
    <h1>仪表盘</h1>
    <div class="stats-grid">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon" style="background: #409eff;">
            <el-icon><Goods /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ productCount }}</div>
            <div class="stat-label">商品总数</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon" style="background: #67c23a;">
            <el-icon><Document /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ orderCount }}</div>
            <div class="stat-label">订单总数</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon" style="background: #e6a23c;">
            <el-icon><Warning /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ lowStockCount }}</div>
            <div class="stat-label">低库存商品</div>
          </div>
        </div>
      </el-card>
      
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-icon" style="background: #f56c6c;">
            <el-icon><User /></el-icon>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ userCount }}</div>
            <div class="stat-label">用户总数</div>
          </div>
        </div>
      </el-card>
    </div>
    
    <el-card class="low-stock-card" v-if="lowStockProducts.length > 0">
      <template #header>
        <div class="card-header">
          <span>低库存商品提醒</span>
          <el-tag type="warning">当前阈值: {{ stockThreshold }}</el-tag>
        </div>
      </template>
      <el-table :data="lowStockProducts" style="width: 100%">
        <el-table-column prop="name" label="商品名称" />
        <el-table-column prop="stock" label="当前库存">
          <template #default="scope">
            <el-tag :type="scope.row.stock === 0 ? 'danger' : 'warning'">
              {{ scope.row.stock }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="价格">
          <template #default="scope">
            ¥{{ scope.row.price }}
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button type="primary" size="small" @click="goToProducts(scope.row.id)">
              去补货
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Goods, Document, Warning, User } from '@element-plus/icons-vue'
import { getLowStockProducts, getStockThreshold } from '../../api/admin'
import { getProducts } from '../../api/product'
import { getAllOrders } from '../../api/order'
import { getAllUsers } from '../../api/user'

export default {
  name: 'Dashboard',
  components: {
    Goods,
    Document,
    Warning,
    User
  },
  setup() {
    const router = useRouter()
    const productCount = ref(0)
    const orderCount = ref(0)
    const lowStockCount = ref(0)
    const userCount = ref(0)
    const lowStockProducts = ref([])
    const stockThreshold = ref(10)
    
    const loadStats = async () => {
      try {
        // 加载商品统计
        const products = await getProducts()
        productCount.value = products?.length || 0
        
        // 加载订单统计
        const orders = await getAllOrders()
        orderCount.value = orders?.length || 0
        
        // 加载低库存商品
        const lowStockData = await getLowStockProducts()
        lowStockProducts.value = lowStockData.products || []
        lowStockCount.value = lowStockData.count || 0
        
        // 加载库存阈值
        const thresholdData = await getStockThreshold()
        stockThreshold.value = thresholdData.threshold || 10
        
        // 加载用户统计
        try {
          const users = await getAllUsers()
          userCount.value = Array.isArray(users) ? users.length : 0
        } catch (error) {
          console.error('加载用户统计失败:', error)
          userCount.value = 0
        }
      } catch (error) {
        console.error('加载统计数据失败:', error)
      }
    }
    
    const goToProducts = (productId) => {
      router.push(`/admin/products?edit=${productId}`)
    }
    
    onMounted(() => {
      loadStats()
    })
    
    return {
      productCount,
      orderCount,
      lowStockCount,
      userCount,
      lowStockProducts,
      stockThreshold,
      goToProducts
    }
  }
}
</script>

<style scoped>
.dashboard {
  padding: 20px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  border-radius: 12px;
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 24px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 32px;
  font-weight: 600;
  color: #1d1d1f;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #86868b;
}

.low-stock-card {
  margin-top: 30px;
  border-radius: 12px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>

