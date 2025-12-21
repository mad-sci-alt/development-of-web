<template>
  <div class="products-page">
    <Header />
    <div class="apple-section">
      <div class="apple-container">
        <h1 class="apple-title">商品列表</h1>
        
        <div class="filter-section">
          <el-input
            v-model="searchKeyword"
            placeholder="搜索商品名称（支持模糊查询）..."
            class="search-input"
            @keyup.enter="loadProducts"
            clearable
            @clear="loadProducts"
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
          
          <el-select v-model="selectedCategory" placeholder="选择分类" @change="loadProducts">
            <el-option label="全部" value="" />
            <el-option
              v-for="category in categories"
              :key="category.id"
              :label="category.name"
              :value="category.id"
            />
          </el-select>
        </div>
        
        <div class="products-grid" v-if="products.length > 0">
          <div 
            v-for="product in products" 
            :key="product.id" 
            class="product-card apple-card"
            @click="goToProduct(product.id)"
          >
            <div class="product-image">
              <img :src="product.image || '/placeholder.jpg'" :alt="product.name" />
            </div>
            <div class="product-info">
              <h3 class="product-name">{{ product.name }}</h3>
              <p class="product-description">{{ product.description }}</p>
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
import { ref, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { Search } from '@element-plus/icons-vue'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { getProducts } from '../api/product'
import { getCategories } from '../api/category'

export default {
  name: 'Products',
  components: {
    Header,
    Footer,
    Search
  },
  setup() {
    const router = useRouter()
    const route = useRoute()
    const products = ref([])
    const categories = ref([])
    const searchKeyword = ref('')
    const selectedCategory = ref('')
    
    // 从路由参数中获取搜索关键词
    if (route.query.keyword) {
      searchKeyword.value = route.query.keyword
    }
    
    const loadProducts = async () => {
      try {
        const params = {}
        // 优先使用搜索关键词进行模糊查询
        if (searchKeyword.value && searchKeyword.value.trim()) {
          params.name = searchKeyword.value.trim()
        }
        // 如果有关键词，分类筛选会被忽略（因为模糊查询更重要）
        if (selectedCategory.value && !searchKeyword.value) {
          params.categoryId = selectedCategory.value
        }
        const data = await getProducts(params)
        products.value = data || []
      } catch (error) {
        console.error('加载商品失败:', error)
      }
    }
    
    const loadCategories = async () => {
      try {
        const data = await getCategories()
        categories.value = data || []
      } catch (error) {
        console.error('加载分类失败:', error)
      }
    }
    
    const goToProduct = (id) => {
      router.push(`/product/${id}`)
    }
    
    // 监听路由参数变化，当从Header搜索跳转过来时自动搜索
    watch(() => route.query.keyword, (newKeyword) => {
      if (newKeyword) {
        searchKeyword.value = newKeyword
        loadProducts()
      }
    }, { immediate: true })
    
    onMounted(() => {
      loadCategories()
      loadProducts()
    })
    
    return {
      products,
      categories,
      searchKeyword,
      selectedCategory,
      loadProducts,
      goToProduct
    }
  }
}
</script>

<style scoped>
.products-page {
  min-height: 100vh;
}

.filter-section {
  display: flex;
  gap: 20px;
  margin-bottom: 40px;
  max-width: 600px;
}

.search-input {
  flex: 1;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 30px;
}

.product-card {
  cursor: pointer;
  overflow: hidden;
}

.product-image {
  width: 100%;
  height: 280px;
  overflow: hidden;
  background: #f5f5f7;
  margin-bottom: 20px;
  border-radius: 12px;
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
  font-size: 20px;
  font-weight: 500;
  margin-bottom: 10px;
  color: #1d1d1f;
}

.product-description {
  font-size: 14px;
  color: #86868b;
  margin-bottom: 15px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.product-price {
  font-size: 24px;
  font-weight: 600;
  color: #0071e3;
}
</style>

