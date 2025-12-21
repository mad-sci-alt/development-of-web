<template>
  <div class="favorites-page">
    <Header />
    <div class="apple-section">
      <div class="apple-container">
        <h1 class="apple-title">我的收藏</h1>
        <div class="favorites-grid" v-if="favorites.length > 0">
          <div
            v-for="favorite in favorites"
            :key="favorite.id"
            class="favorite-card apple-card"
          >
            <div class="favorite-image" @click="goToProduct(favorite.productId)">
              <img 
                :src="getImageUrl(favorite.productImage)" 
                :alt="favorite.productName || '商品'"
                @error="handleImageError"
              />
              <el-button
                type="danger"
                circle
                class="remove-button"
                @click.stop="removeFavorite(favorite.productId)"
              >
                <el-icon><Delete /></el-icon>
              </el-button>
            </div>
            <div class="favorite-info">
              <h3 @click="goToProduct(favorite.productId)" class="favorite-name">
                {{ favorite.productName || '商品名称' }}
              </h3>
              <p class="favorite-price" v-if="favorite.productPrice">
                ¥{{ favorite.productPrice }}
              </p>
            </div>
          </div>
        </div>
        <el-empty v-else description="暂无收藏" />
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Delete } from '@element-plus/icons-vue'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { getFavorites, removeFavorite as removeFavoriteApi } from '../api/favorite'

export default {
  name: 'Favorites',
  components: {
    Header,
    Delete
  },
  setup() {
    const router = useRouter()
    const favorites = ref([])
    
    const loadFavorites = async () => {
      try {
        const data = await getFavorites()
        console.log('收藏数据:', data) // 调试用
        favorites.value = data || []
        // 调试：打印每个收藏项的图片路径
        favorites.value.forEach((fav, index) => {
          console.log(`收藏项 ${index}:`, {
            id: fav.id,
            productId: fav.productId,
            productName: fav.productName,
            productImage: fav.productImage,
            imageUrl: getImageUrl(fav.productImage)
          })
        })
        // 确保每个收藏项都有productId
        favorites.value = favorites.value.map(fav => {
          if (!fav.productId && fav.id) {
            console.warn('收藏项缺少productId:', fav)
          }
          return fav
        })
      } catch (error) {
        console.error('加载收藏失败:', error)
        ElMessage.error('加载收藏失败')
      }
    }
    
    const removeFavorite = async (productId) => {
      try {
        await removeFavoriteApi(productId)
        ElMessage.success('已取消收藏')
        loadFavorites()
      } catch (error) {
        ElMessage.error('操作失败')
      }
    }
    
    const goToProduct = (id) => {
      if (id) {
        router.push(`/product/${id}`)
      }
    }
    
    const getImageUrl = (imagePath) => {
      if (!imagePath || imagePath.trim() === '') {
        return '/placeholder.jpg'
      }
      // 如果是完整URL，直接返回
      if (imagePath.startsWith('http://') || imagePath.startsWith('https://')) {
        return imagePath
      }
      // 如果已经是/api/开头的完整路径，直接返回
      if (imagePath.startsWith('/api/')) {
        return imagePath
      }
      // 如果以/static/或/uploads/开头，添加/api前缀
      if (imagePath.startsWith('/static/') || imagePath.startsWith('/uploads/')) {
        return `/api${imagePath}`
      }
      // 如果只是文件名（不包含/），作为静态资源处理
      if (!imagePath.includes('/')) {
        return `/api/static/${imagePath}`
      }
      // 如果以/开头但不是/static/或/uploads/，添加/api前缀
      if (imagePath.startsWith('/')) {
        return `/api${imagePath}`
      }
      // 否则作为上传文件处理
      return `/api/uploads/${imagePath}`
    }
    
    const handleImageError = (event) => {
      // 图片加载失败时，显示占位图
      event.target.src = '/placeholder.jpg'
    }
    
    onMounted(() => {
      loadFavorites()
    })
    
    return {
      favorites,
      removeFavorite,
      goToProduct,
      getImageUrl,
      handleImageError
    }
  }
}
</script>

<style scoped>
.favorites-page {
  min-height: 100vh;
}

.favorites-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 30px;
  margin-top: 40px;
}

.favorite-card {
  position: relative;
  overflow: hidden;
}

.favorite-image {
  position: relative;
  width: 100%;
  height: 250px;
  overflow: hidden;
  background: #f5f5f7;
  margin-bottom: 20px;
  border-radius: 12px;
}

.favorite-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.remove-button {
  position: absolute;
  top: 10px;
  right: 10px;
}

.favorite-name {
  font-size: 18px;
  font-weight: 500;
  cursor: pointer;
  color: #1d1d1f;
  transition: color 0.3s;
}

.favorite-name:hover {
  color: #0071e3;
}

.favorite-info {
  padding: 0 10px;
}

.favorite-price {
  font-size: 20px;
  font-weight: 600;
  color: #0071e3;
  margin-top: 10px;
}

.favorite-card {
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
}

.favorite-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}
</style>

