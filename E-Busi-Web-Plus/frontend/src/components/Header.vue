<template>
  <header class="header">
    <div class="header-container">
      <div class="header-content">
        <router-link to="/" class="logo">
          <h1>E-Busi</h1>
        </router-link>
        
        <!-- 搜索框 -->
        <div class="search-section">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索商品名称..."
            class="search-input"
            @keyup.enter="handleSearch"
            @clear="handleClear"
            clearable
            size="default"
          >
            <template #prefix>
              <el-icon class="search-icon"><Search /></el-icon>
            </template>
          </el-input>
        </div>
        
        <nav class="nav">
          <router-link to="/" class="nav-link">首页</router-link>
          <router-link to="/products" class="nav-link">商品</router-link>
          <template v-if="isAuthenticated">
            <router-link to="/cart" class="nav-link cart-link">
              <span>购物车</span>
              <el-badge :value="cartCount" v-if="cartCount > 0" class="cart-badge" />
            </router-link>
            <router-link to="/favorites" class="nav-link">收藏</router-link>
            <router-link to="/orders" class="nav-link">订单</router-link>
            <el-dropdown @command="handleCommand">
              <span class="user-dropdown">
                {{ userInfo?.username }}
                <el-icon><ArrowDown /></el-icon>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile">个人中心</el-dropdown-item>
                  <el-dropdown-item v-if="isAdmin" command="admin">后台管理</el-dropdown-item>
                  <el-dropdown-item divided command="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template v-else>
            <router-link to="/login" class="nav-link">登录</router-link>
            <router-link to="/register" class="nav-link">注册</router-link>
          </template>
        </nav>
      </div>
    </div>
  </header>
</template>

<script>
import { ref, computed } from 'vue'
import { useStore } from 'vuex'
import { useRouter, useRoute } from 'vue-router'
import { ArrowDown, Search } from '@element-plus/icons-vue'

export default {
  name: 'Header',
  components: {
    ArrowDown,
    Search
  },
  setup() {
    const store = useStore()
    const router = useRouter()
    const route = useRoute()
    const searchKeyword = ref('')
    
    const isAuthenticated = computed(() => store.getters.isAuthenticated)
    const userInfo = computed(() => store.state.user.userInfo)
    const cartCount = computed(() => store.getters.cartCount)
    const isAdmin = computed(() => {
      const role = store.getters.userRole
      return role && role.toUpperCase() === 'ADMIN'
    })
    
    // 从路由参数中获取搜索关键词
    if (route.query.keyword) {
      searchKeyword.value = route.query.keyword
    }
    
    const handleSearch = () => {
      if (searchKeyword.value && searchKeyword.value.trim()) {
        // 跳转到商品列表页，并传递搜索关键词
        router.push({
          path: '/products',
          query: { keyword: searchKeyword.value.trim() }
        })
      } else {
        // 如果搜索框为空，跳转到商品列表页（显示所有商品）
        router.push('/products')
      }
    }
    
    const handleClear = () => {
      // 如果当前在商品列表页，清除搜索后刷新页面
      if (route.path === '/products') {
        router.push('/products')
      }
    }
    
    const handleCommand = (command) => {
      if (command === 'logout') {
        store.dispatch('logout')
        router.push('/')
      } else if (command === 'profile') {
        router.push('/profile')
      } else if (command === 'admin') {
        router.push('/admin')
      }
    }
    
    return {
      searchKeyword,
      isAuthenticated,
      userInfo,
      cartCount,
      isAdmin,
      handleCommand,
      handleSearch,
      handleClear
    }
  }
}
</script>

<style scoped>
.header {
  background: rgba(251, 251, 253, 0.8);
  backdrop-filter: saturate(180%) blur(20px);
  position: sticky;
  top: 0;
  z-index: 1000;
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.header-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 24px;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 52px;
  gap: 24px;
}

.logo {
  text-decoration: none;
  color: #1d1d1f;
  flex-shrink: 0;
}

.logo h1 {
  font-size: 20px;
  font-weight: 600;
  letter-spacing: -0.01em;
  margin: 0;
}

/* 搜索框样式 */
.search-section {
  flex: 1;
  max-width: 500px;
  margin: 0 auto;
}

.search-input {
  width: 100%;
}

.search-input :deep(.el-input__wrapper) {
  border-radius: 20px;
  background: rgba(0, 0, 0, 0.04);
  border: 1px solid rgba(0, 0, 0, 0.1);
  transition: all 0.3s;
  box-shadow: none;
}

.search-input :deep(.el-input__wrapper:hover) {
  background: rgba(0, 0, 0, 0.06);
  border-color: rgba(0, 0, 0, 0.15);
}

.search-input :deep(.el-input__wrapper.is-focus) {
  background: #fff;
  border-color: #0071e3;
  box-shadow: 0 0 0 3px rgba(0, 113, 227, 0.1);
}

.search-input :deep(.el-input__inner) {
  font-size: 14px;
  color: #1d1d1f;
}

.search-icon {
  color: #86868b;
  font-size: 16px;
}

.nav {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-shrink: 0;
}

.nav-link {
  text-decoration: none;
  color: #1d1d1f;
  font-size: 13px;
  font-weight: 400;
  transition: color 0.3s;
  position: relative;
  padding: 8px 12px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  gap: 4px;
}

.nav-link:hover {
  color: #0071e3;
  background: rgba(0, 113, 227, 0.05);
}

.nav-link.router-link-active {
  color: #0071e3;
  background: rgba(0, 113, 227, 0.08);
}

.cart-link {
  position: relative;
}

.cart-badge {
  position: absolute;
  top: -2px;
  right: -2px;
  transform: scale(0.85);
}

.user-dropdown {
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 6px;
  color: #1d1d1f;
  font-size: 13px;
  padding: 8px 12px;
  border-radius: 8px;
  transition: all 0.3s;
}

.user-dropdown:hover {
  color: #0071e3;
  background: rgba(0, 113, 227, 0.05);
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .search-section {
    max-width: 300px;
  }
  
  .nav {
    gap: 4px;
  }
  
  .nav-link {
    padding: 8px 10px;
    font-size: 12px;
  }
}

@media (max-width: 768px) {
  .header-container {
    padding: 0 16px;
  }
  
  .header-content {
    height: 48px;
    gap: 12px;
  }
  
  .logo h1 {
    font-size: 18px;
  }
  
  .search-section {
    max-width: 200px;
  }
  
  .nav {
    gap: 2px;
  }
  
  .nav-link {
    padding: 6px 8px;
    font-size: 12px;
  }
  
  .nav-link span {
    display: none;
  }
  
  .user-dropdown {
    padding: 6px 8px;
    font-size: 12px;
  }
}

@media (max-width: 480px) {
  .search-section {
    display: none;
  }
  
  .nav-link {
    padding: 6px;
  }
}
</style>

