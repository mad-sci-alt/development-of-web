<template>
  <div class="home">
    <Header />
    <div class="hero-section">
      <div class="hero-content">
        <h1 class="hero-title">欢迎来到 E-Busi</h1>
        <p class="hero-subtitle">发现您喜爱的商品</p>
        <router-link to="/products" class="hero-button">开始购物</router-link>
      </div>
    </div>
    
    <div class="apple-section">
      <div class="apple-container">
        <h2 class="apple-title">热门商品</h2>
        <div class="products-grid" v-if="products.length > 0">
          <div 
            v-for="product in products.slice(0, 8)" 
            :key="product.id" 
            class="product-card apple-card"
            @click="goToProduct(product.id)"
          >
            <div class="product-image">
              <img :src="product.image || '/placeholder.jpg'" :alt="product.name" />
            </div>
            <div class="product-info">
              <h3 class="product-name">{{ product.name }}</h3>
              <p class="product-price">¥{{ product.price }}</p>
            </div>
          </div>
        </div>
        <el-empty v-else description="暂无商品" />
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { getProducts } from '../api/product'

export default {
  name: 'Home',
  components: {
    Header,
    Footer
  },
  setup() {
    const router = useRouter()
    const products = ref([])
    
    const loadProducts = async () => {
      try {
        const data = await getProducts()
        products.value = data || []
      } catch (error) {
        console.error('加载商品失败:', error)
      }
    }
    
    const goToProduct = (id) => {
      router.push(`/product/${id}`)
    }
    
    onMounted(() => {
      loadProducts()
    })
    
    return {
      products,
      goToProduct
    }
  }
}
</script>

<style scoped>
.home {
  min-height: 100vh;
}

.hero-section {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  padding: 120px 20px;
  text-align: center;
}

.hero-content {
  max-width: 800px;
  margin: 0 auto;
}

.hero-title {
  font-size: 64px;
  font-weight: 600;
  margin-bottom: 20px;
  letter-spacing: -0.02em;
}

.hero-subtitle {
  font-size: 24px;
  margin-bottom: 40px;
  opacity: 0.9;
}

.hero-button {
  display: inline-block;
  background: #fff;
  color: #667eea;
  padding: 14px 32px;
  border-radius: 22px;
  text-decoration: none;
  font-size: 17px;
  font-weight: 500;
  transition: transform 0.3s ease;
}

.hero-button:hover {
  transform: scale(1.05);
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 30px;
  margin-top: 40px;
}

.product-card {
  cursor: pointer;
  overflow: hidden;
}

.product-image {
  width: 100%;
  height: 250px;
  overflow: hidden;
  background: #f5f5f7;
  margin-bottom: 20px;
}

.product-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.product-card:hover .product-image img {
  transform: scale(1.1);
}

.product-name {
  font-size: 18px;
  font-weight: 500;
  margin-bottom: 10px;
  color: #1d1d1f;
}

.product-price {
  font-size: 24px;
  font-weight: 600;
  color: #0071e3;
}
</style>

