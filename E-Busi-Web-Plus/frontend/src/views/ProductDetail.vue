<template>
  <div class="product-detail-page">
    <Header />
    <div class="apple-section" v-if="product">
      <div class="apple-container">
        <div class="product-detail">
          <div class="product-image-section">
            <img :src="product.image || '/placeholder.jpg'" :alt="product.name" />
          </div>
          <div class="product-info-section">
            <h1 class="product-title">{{ product.name }}</h1>
            <p class="product-price">¥{{ product.price }}</p>
            <p class="product-description">{{ product.description }}</p>
            <div class="product-stock">
              <span>库存: {{ product.stock }}</span>
            </div>
            <div class="product-actions">
              <el-input-number 
                v-model="quantity" 
                :min="1" 
                :max="product.stock"
                class="quantity-input"
              />
              <el-button 
                type="primary" 
                size="large"
                @click="addToCart"
                :disabled="!isAuthenticated"
              >
                加入购物车
              </el-button>
              <el-button 
                type="success" 
                size="large"
                @click="toggleFavorite"
                :disabled="!isAuthenticated"
              >
                {{ isFavorited ? '取消收藏' : '收藏' }}
              </el-button>
            </div>
            <el-alert
              v-if="!isAuthenticated"
              title="请先登录"
              type="warning"
              :closable="false"
              style="margin-top: 20px;"
            />
          </div>
        </div>
        
        <!-- 价格历史曲线 -->
        <div class="price-history-section">
          <h2 class="section-title">价格历史</h2>
          <div class="price-chart-container">
            <div v-if="priceHistory.length > 0" class="chart-wrapper">
              <div id="priceChart" style="width: 100%; height: 300px;"></div>
            </div>
            <el-empty v-else description="暂无价格历史记录" />
          </div>
        </div>
      </div>
    </div>
    <el-skeleton v-else :rows="10" animated />
    <Footer />
  </div>
</template>

<script>
import { ref, computed, onMounted, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import * as echarts from 'echarts'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { getProduct } from '../api/product'
import { addToCart } from '../api/cart'
import { getFavorites, addFavorite, removeFavorite } from '../api/favorite'
import { getPriceHistory } from '../api/priceHistory'

export default {
  name: 'ProductDetail',
  components: {
    Header,
    Footer
  },
  setup() {
    const route = useRoute()
    const router = useRouter()
    const store = useStore()
    const product = ref(null)
    const quantity = ref(1)
    const favorites = ref([])
    const priceHistory = ref([])
    let priceChart = null
    
    const isAuthenticated = computed(() => store.getters.isAuthenticated)
    const isFavorited = computed(() => {
      if (!product.value) return false
      return favorites.value.some(f => f.productId === product.value.id)
    })
    
    const loadProduct = async () => {
      try {
        const id = route.params.id
        const data = await getProduct(id)
        product.value = data
        
        // 商品加载成功后，加载价格历史
        if (data && data.id) {
          await loadPriceHistory(data.id)
        }
      } catch (error) {
        ElMessage.error('加载商品失败')
        router.push('/products')
      }
    }
    
    const loadFavorites = async () => {
      if (!isAuthenticated.value) return
      try {
        const data = await getFavorites()
        favorites.value = data || []
      } catch (error) {
        console.error('加载收藏失败:', error)
      }
    }
    
    const loadPriceHistory = async (productId) => {
      if (!productId) return
      try {
        const data = await getPriceHistory(productId)
        priceHistory.value = data || []
        
        // 如果有历史数据，绘制图表
        if (priceHistory.value.length > 0) {
          nextTick(() => {
            renderPriceChart()
          })
        }
      } catch (error) {
        console.error('加载价格历史失败:', error)
      }
    }
    
    const renderPriceChart = () => {
      if (!priceHistory.value || priceHistory.value.length === 0) return
      
      const chartDom = document.getElementById('priceChart')
      if (!chartDom) return
      
      if (priceChart) {
        priceChart.dispose()
      }
      
      priceChart = echarts.init(chartDom)
      
      // 准备数据（按时间倒序，然后反转以便从早到晚显示）
      const sortedHistory = [...priceHistory.value].reverse()
      const dates = sortedHistory.map(item => {
        const date = new Date(item.createTime)
        return `${date.getMonth() + 1}/${date.getDate()}`
      })
      const prices = sortedHistory.map(item => parseFloat(item.newPrice))
      
      // 添加当前价格
      if (product.value && product.value.price) {
        dates.push('当前')
        prices.push(parseFloat(product.value.price))
      }
      
      const option = {
        title: {
          text: '价格走势',
          left: 'center',
          textStyle: {
            fontSize: 16,
            fontWeight: 500
          }
        },
        tooltip: {
          trigger: 'axis',
          formatter: (params) => {
            const data = params[0]
            return `${data.name}<br/>价格: ¥${data.value}`
          }
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: dates,
          axisLabel: {
            rotate: 45
          }
        },
        yAxis: {
          type: 'value',
          name: '价格(¥)',
          axisLabel: {
            formatter: '¥{value}'
          }
        },
        series: [
          {
            name: '价格',
            type: 'line',
            smooth: true,
            data: prices,
            itemStyle: {
              color: '#0071e3'
            },
            areaStyle: {
              color: {
                type: 'linear',
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [
                  { offset: 0, color: 'rgba(0, 113, 227, 0.3)' },
                  { offset: 1, color: 'rgba(0, 113, 227, 0.1)' }
                ]
              }
            },
            markPoint: {
              data: [
                { type: 'max', name: '最高价' },
                { type: 'min', name: '最低价' }
              ]
            }
          }
        ]
      }
      
      priceChart.setOption(option)
      
      // 响应式调整
      window.addEventListener('resize', () => {
        if (priceChart) {
          priceChart.resize()
        }
      })
    }
    
    const addToCartHandler = async () => {
      if (!isAuthenticated.value) {
        router.push('/login')
        return
      }
      try {
        await addToCart({
          productId: product.value.id,
          quantity: quantity.value
        })
        ElMessage.success('已加入购物车')
      } catch (error) {
        ElMessage.error('加入购物车失败')
      }
    }
    
    const toggleFavorite = async () => {
      if (!isAuthenticated.value) {
        router.push('/login')
        return
      }
      try {
        if (isFavorited.value) {
          await removeFavorite(product.value.id)
          ElMessage.success('已取消收藏')
        } else {
          await addFavorite({ productId: product.value.id })
          ElMessage.success('已添加收藏')
        }
        loadFavorites()
      } catch (error) {
        ElMessage.error('操作失败')
      }
    }
    
    onMounted(async () => {
      await loadProduct()
      loadFavorites()
    })
    
    return {
      product,
      quantity,
      favorites,
      priceHistory,
      isAuthenticated,
      isFavorited,
      addToCart: addToCartHandler,
      toggleFavorite
    }
  }
}
</script>

<style scoped>
.product-detail-page {
  min-height: 100vh;
}

.product-detail {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 60px;
  margin-top: 40px;
}

.product-image-section {
  width: 100%;
}

.product-image-section img {
  width: 100%;
  border-radius: 18px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.product-info-section {
  padding: 20px 0;
}

.product-title {
  font-size: 42px;
  font-weight: 600;
  margin-bottom: 20px;
  color: #1d1d1f;
}

.product-price {
  font-size: 36px;
  font-weight: 600;
  color: #0071e3;
  margin-bottom: 30px;
}

.product-description {
  font-size: 17px;
  line-height: 1.6;
  color: #86868b;
  margin-bottom: 30px;
}

.product-stock {
  font-size: 16px;
  color: #86868b;
  margin-bottom: 30px;
}

.product-actions {
  display: flex;
  gap: 15px;
  align-items: center;
}

.quantity-input {
  width: 120px;
}

.price-history-section {
  margin-top: 60px;
  padding-top: 40px;
  border-top: 1px solid #e5e5e7;
}

.section-title {
  font-size: 28px;
  font-weight: 600;
  margin-bottom: 30px;
  color: #1d1d1f;
}

.price-chart-container {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.chart-wrapper {
  width: 100%;
}

@media (max-width: 768px) {
  .product-detail {
    grid-template-columns: 1fr;
    gap: 30px;
  }
}
</style>

