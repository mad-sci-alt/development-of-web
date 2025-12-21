<template>
  <div class="admin-layout">
    <el-container>
      <el-aside width="200px" class="admin-sidebar">
        <div class="sidebar-header">
          <h2>管理后台</h2>
        </div>
        <el-menu
          :default-active="activeMenu"
          router
          class="admin-menu"
        >
          <el-menu-item index="/admin">
            <el-icon><DataBoard /></el-icon>
            <span>仪表盘</span>
          </el-menu-item>
          <el-menu-item index="/admin/products">
            <el-icon><Goods /></el-icon>
            <span>商品管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/categories">
            <el-icon><Menu /></el-icon>
            <span>分类管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/orders">
            <el-icon><Document /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/users">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header class="admin-header">
          <div class="header-left">
            <el-breadcrumb separator="/">
              <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
              <el-breadcrumb-item>管理后台</el-breadcrumb-item>
            </el-breadcrumb>
          </div>
          <div class="header-right">
            <router-link to="/" class="back-link">返回前台</router-link>
          </div>
        </el-header>
        <el-main class="admin-main">
          <!-- 低库存提醒 -->
          <el-alert
            v-if="lowStockCount > 0"
            :title="`有 ${lowStockCount} 个商品库存不足，需要及时补货！`"
            type="warning"
            :closable="false"
            show-icon
            class="low-stock-alert"
          >
            <template #default>
              <div class="alert-content">
                <span>当前库存阈值: {{ stockThreshold }}</span>
                <el-button type="warning" size="small" @click="showLowStockDialog = true">
                  查看详情
                </el-button>
              </div>
            </template>
          </el-alert>
          
          <router-view />
        </el-main>
      </el-container>
    </el-container>
    
    <!-- 低库存商品详情对话框 -->
    <el-dialog
      v-model="showLowStockDialog"
      title="低库存商品提醒"
      width="800px"
    >
      <div class="low-stock-list">
        <el-table :data="lowStockProducts" style="width: 100%">
          <el-table-column prop="name" label="商品名称" width="200" />
          <el-table-column prop="stock" label="当前库存" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.stock === 0 ? 'danger' : 'warning'">
                {{ scope.row.stock }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="price" label="价格" width="120">
            <template #default="scope">
              ¥{{ scope.row.price }}
            </template>
          </el-table-column>
          <el-table-column label="操作" width="150">
            <template #default="scope">
              <el-button type="primary" size="small" @click="editProduct(scope.row)">
                补货
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <span>库存阈值设置: </span>
          <el-input-number
            v-model="stockThreshold"
            :min="0"
            :max="1000"
            size="small"
            style="width: 120px; margin: 0 10px;"
          />
          <el-button type="primary" @click="updateThreshold">保存阈值</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { DataBoard, Goods, Menu, Document, User } from '@element-plus/icons-vue'
import { getLowStockProducts, getStockThreshold, setStockThreshold } from '../../api/admin'
import { ElMessage } from 'element-plus'

export default {
  name: 'AdminLayout',
  components: {
    DataBoard,
    Goods,
    Menu,
    Document,
    User
  },
  setup() {
    const route = useRoute()
    const router = useRouter()
    const activeMenu = computed(() => route.path)
    const lowStockProducts = ref([])
    const lowStockCount = ref(0)
    const stockThreshold = ref(10)
    const showLowStockDialog = ref(false)
    
    const loadLowStockProducts = async () => {
      try {
        const data = await getLowStockProducts()
        lowStockProducts.value = data.products || []
        lowStockCount.value = data.count || 0
      } catch (error) {
        console.error('加载低库存商品失败:', error)
      }
    }
    
    const loadStockThreshold = async () => {
      try {
        const data = await getStockThreshold()
        stockThreshold.value = data.threshold || 10
      } catch (error) {
        console.error('加载库存阈值失败:', error)
      }
    }
    
    const updateThreshold = async () => {
      try {
        await setStockThreshold(stockThreshold.value)
        ElMessage.success('阈值设置成功')
        loadLowStockProducts()
        showLowStockDialog.value = false
      } catch (error) {
        ElMessage.error('设置失败')
      }
    }
    
    const editProduct = (product) => {
      router.push(`/admin/products?edit=${product.id}`)
      showLowStockDialog.value = false
    }
    
    onMounted(() => {
      loadLowStockProducts()
      loadStockThreshold()
      // 每30秒刷新一次低库存提醒
      setInterval(() => {
        loadLowStockProducts()
      }, 30000)
    })
    
    return {
      activeMenu,
      lowStockProducts,
      lowStockCount,
      stockThreshold,
      showLowStockDialog,
      updateThreshold,
      editProduct
    }
  }
}
</script>

<style scoped>
.admin-layout {
  min-height: 100vh;
  background: #f5f5f7;
}

.admin-sidebar {
  background: #1d1d1f;
  min-height: 100vh;
}

.sidebar-header {
  padding: 20px;
  color: #fff;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.sidebar-header h2 {
  font-size: 20px;
  font-weight: 600;
  margin: 0;
}

.admin-menu {
  border: none;
  background: #1d1d1f;
}

.admin-menu .el-menu-item {
  color: rgba(255, 255, 255, 0.8);
}

.admin-menu .el-menu-item:hover {
  background: rgba(255, 255, 255, 0.1);
  color: #fff;
}

.admin-menu .el-menu-item.is-active {
  background: #0071e3;
  color: #fff;
}

.admin-header {
  background: #fff;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #e5e5e7;
  padding: 0 20px;
}

.back-link {
  color: #0071e3;
  text-decoration: none;
}

.back-link:hover {
  text-decoration: underline;
}

.admin-main {
  padding: 20px;
}

.low-stock-alert {
  margin-bottom: 20px;
  border-left: 4px solid #e6a23c;
}

.alert-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}

.low-stock-list {
  max-height: 400px;
  overflow-y: auto;
}

.dialog-footer {
  display: flex;
  align-items: center;
}
</style>

