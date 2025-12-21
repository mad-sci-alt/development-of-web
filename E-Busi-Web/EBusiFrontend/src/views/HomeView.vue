<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import { apiService } from '../services/api'

const route = useRoute()
const router = useRouter()
const store = useStore()
const goodsList = ref([])
const loading = ref(false)

// ????
const mockGoods = [
  {
    id: 1,
    goodsname: 'iPhone 15 Pro',
    price: 9999,
    description: '最新款iPhone，搭载A17 Pro芯片，支持USB-C接口',
    image: 'https://via.placeholder.com/280x200/0071e3/ffffff?text=iPhone+15+Pro',
    typename: '手机'
  },
  {
    id: 2,
    goodsname: 'MacBook Air M3',
    price: 12999,
    description: '搭载M3芯片的超薄笔记本电脑，续航长达18小时',
    image: 'https://via.placeholder.com/280x200/0071e3/ffffff?text=MacBook+Air+M3',
    typename: '电脑'
  },
  {
    id: 3,
    goodsname: 'AirPods Pro 2',
    price: 1899,
    description: '主动降噪耳机，支持空间音频，防水防汗',
    image: 'https://via.placeholder.com/280x200/0071e3/ffffff?text=AirPods+Pro+2',
    typename: '耳机'
  },
  {
    id: 4,
    goodsname: 'iPad Pro 12.9',
    price: 8999,
    description: '专业级平板电脑，支持Apple Pencil和Magic Keyboard',
    image: 'https://via.placeholder.com/280x200/0071e3/ffffff?text=iPad+Pro+12.9',
    typename: '平板'
  }
]

// ??????????????
const fetchGoods = async () => {
  loading.value = true
  try {
    const goodsname = route.query.goodsname || ''
    const data = await apiService.goods.list(goodsname)
    goodsList.value = data
  } catch (error) {
    console.error('获取商品列表失败:', error)
    // ????API??????????
    ElMessage.warning('无法连接到服务器，显示模拟数据')
    goodsList.value = mockGoods
  } finally {
    loading.value = false
  }
}

// ???????????
const addToCart = async (id) => {
  // ?????????
  if (store.state.isLogin === '0') {
    ElMessage.warning('请先登录再添加商品到购物车')
    router.push('/login')
    return
  }
  
  try {
    await apiService.goods.addToCart(id)
    ElMessage.success('商品已成功加入购物车')
  } catch (error) {
    console.error('添加商品到购物车失败:', error)
    ElMessage.error(error.message || '添加商品到购物车失败，请稍后重试')
  }
}

// 监听路由参数变化，重新获取商品
watch(
  () => route.query,
  () => {
    fetchGoods()
  },
  { deep: true }
)

// 页面加载时获取商品
onMounted(() => {
  fetchGoods()
})
</script>

<template>
  <div class="home-page">
    <div class="apple-section apple-fade-in">
      <div class="apple-container">
        <h2 class="apple-section-title">商品列表</h2>
        
        <div v-if="loading" class="loading-state">
          <el-loading-spinner></el-loading-spinner>
          <span>加载中...</span>
        </div>
        
        <div v-else-if="goodsList.length === 0" class="apple-empty-state">
          <h3>暂无商品</h3>
          <p>抱歉，没有找到相关商品。</p>
        </div>
        
        <div v-else style="display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 32px; margin-top: 40px;">
          <div v-for="goods in goodsList" :key="goods.id" class="goods-card-apple">
            <img :src="goods.image || 'https://via.placeholder.com/280'" :alt="goods.goodsname" class="goods-image">
            <div class="goods-content">
              <div class="goods-type">{{ goods.typename }}</div>
              <h3 class="goods-title">{{ goods.goodsname }}</h3>
              <p class="goods-description">{{ goods.description }}</p>
              <div class="goods-price">?{{ goods.price }}</div>
              <button @click="addToCart(goods.id)" class="apple-button">加入购物车</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.home-page {
  padding: 20px 0;
}

.apple-section-title {
  font-size: 28px;
  font-weight: 600;
  color: #1d1d1f;
  margin-bottom: 20px;
  text-align: center;
}

.loading-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 0;
  color: #86868b;
}

.loading-state span {
  margin-top: 10px;
  font-size: 14px;
}

.apple-empty-state {
  text-align: center;
  padding: 60px 0;
  color: #86868b;
}

.apple-empty-state h3 {
  font-size: 20px;
  font-weight: 500;
  color: #1d1d1f;
  margin-bottom: 10px;
}

.goods-card-apple {
  background-color: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.goods-card-apple:hover {
  transform: translateY(-5px);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.15);
}

.goods-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.goods-content {
  padding: 20px;
}

.goods-type {
  font-size: 12px;
  color: #86868b;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  margin-bottom: 8px;
}

.goods-title {
  font-size: 18px;
  font-weight: 600;
  color: #1d1d1f;
  margin-bottom: 12px;
  line-height: 1.3;
}

.goods-description {
  font-size: 14px;
  color: #6e6e73;
  line-height: 1.5;
  margin-bottom: 16px;
  height: 60px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
}

.goods-price {
  font-size: 20px;
  font-weight: 600;
  color: #0071e3;
  margin-bottom: 16px;
}

.apple-button {
  width: 100%;
  padding: 12px;
  border: none;
  border-radius: 4px;
  background-color: #0071e3;
  color: white;
  font-size: 16px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.2s ease;
}

.apple-button:hover {
  background-color: #0077ed;
}
</style>
