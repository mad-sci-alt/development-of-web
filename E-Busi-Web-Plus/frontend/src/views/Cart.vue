<template>
  <div class="cart-page">
    <Header />
    <div class="apple-section">
      <div class="apple-container">
        <h1 class="apple-title">购物车</h1>
        <div v-if="cartItems.length > 0" class="cart-content">
          <div class="cart-items">
            <div v-for="item in cartItems" :key="item.id" class="cart-item apple-card">
              <div class="item-info">
                <img :src="item.productImage || '/placeholder.jpg'" :alt="item.productName" />
                <div class="item-details">
                  <h3>{{ item.productName }}</h3>
                  <p class="item-price">¥{{ item.price }}</p>
                </div>
              </div>
              <div class="item-actions">
                <el-input-number
                  v-model="item.quantity"
                  :min="1"
                  @change="updateQuantity(item)"
                />
                <el-button type="danger" @click="removeItem(item.id)">删除</el-button>
              </div>
            </div>
          </div>
          <div class="cart-summary apple-card">
            <h3>订单摘要</h3>
            <div class="summary-row">
              <span>商品总数:</span>
              <span>{{ totalQuantity }}</span>
            </div>
            <div class="summary-row">
              <span>总金额:</span>
              <span class="total-price">¥{{ totalAmount }}</span>
            </div>
            <el-button type="primary" size="large" class="checkout-button" @click="checkout">
              结算
            </el-button>
          </div>
        </div>
        <div v-else class="empty-cart">
          <el-empty description="购物车是空的">
            <template #image>
              <div class="empty-cart-icon">🛒</div>
            </template>
            <template #description>
              <p class="empty-text">您的购物车还没有商品</p>
              <p class="empty-hint">快去挑选心仪的商品吧！</p>
            </template>
            <el-button type="primary" size="large" @click="goToProducts" class="go-shopping-btn">
              <el-icon><ShoppingCart /></el-icon>
              去购物
            </el-button>
          </el-empty>
        </div>
      </div>
    </div>
    <Footer />
  </div>
</template>

<script>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { ShoppingCart } from '@element-plus/icons-vue'
import Header from '../components/Header.vue'
import Footer from '../components/Footer.vue'
import { getCart, deleteCartItem } from '../api/cart'
import { createOrder } from '../api/order'

export default {
  name: 'Cart',
  components: {
    Header
  },
  setup() {
    const router = useRouter()
    const cartItems = ref([])
    
    const totalQuantity = computed(() => {
      return cartItems.value.reduce((sum, item) => sum + item.quantity, 0)
    })
    
    const totalAmount = computed(() => {
      return cartItems.value.reduce((sum, item) => sum + (item.price * item.quantity), 0).toFixed(2)
    })
    
    const loadCart = async () => {
      try {
        const data = await getCart()
        cartItems.value = data || []
      } catch (error) {
        console.error('加载购物车失败:', error)
      }
    }
    
    const updateQuantity = async (item) => {
      // 这里应该调用更新接口，暂时简化处理
      console.log('更新数量:', item)
    }
    
    const removeItem = async (id) => {
      try {
        await deleteCartItem(id)
        ElMessage.success('已删除')
        loadCart()
      } catch (error) {
        ElMessage.error('删除失败')
      }
    }
    
    const goToProducts = () => {
      router.push('/products')
    }
    
    const checkout = async () => {
      if (cartItems.value.length === 0) {
        ElMessage.warning('购物车是空的')
        return
      }
      
      try {
        const { value: form } = await ElMessageBox.prompt('请输入收货地址', '结算', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          inputPlaceholder: '请输入详细地址'
        })
        
        const { value: receiver } = await ElMessageBox.prompt('请输入收货人', '结算', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          inputPlaceholder: '请输入收货人姓名'
        })
        
        const { value: phone } = await ElMessageBox.prompt('请输入联系电话', '结算', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          inputPlaceholder: '请输入手机号'
        })
        
        const items = cartItems.value.map(item => ({
          productId: item.productId,
          productName: item.productName,
          productImage: item.productImage,
          price: item.price,
          quantity: item.quantity,
          subtotal: item.price * item.quantity
        }))
        
        await createOrder({
          totalAmount: totalAmount.value,
          address: form,
          receiver: receiver,
          phone: phone,
          items: items
        })
        
        ElMessage.success('订单创建成功')
        router.push('/orders')
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('创建订单失败')
        }
      }
    }
    
    onMounted(() => {
      loadCart()
    })
    
    return {
      cartItems,
      totalQuantity,
      totalAmount,
      updateQuantity,
      removeItem,
      checkout,
      goToProducts,
      ShoppingCart
    }
  }
}
</script>

<style scoped>
.cart-page {
  min-height: 100vh;
}

.cart-content {
  display: grid;
  grid-template-columns: 1fr 350px;
  gap: 30px;
  margin-top: 40px;
}

.cart-items {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.cart-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
}

.item-info {
  display: flex;
  gap: 20px;
  flex: 1;
}

.item-info img {
  width: 120px;
  height: 120px;
  object-fit: cover;
  border-radius: 12px;
}

.item-details h3 {
  font-size: 18px;
  margin-bottom: 10px;
}

.item-price {
  font-size: 20px;
  font-weight: 600;
  color: #0071e3;
}

.item-actions {
  display: flex;
  gap: 15px;
  align-items: center;
}

.cart-summary {
  padding: 30px;
  height: fit-content;
  position: sticky;
  top: 100px;
}

.cart-summary h3 {
  font-size: 24px;
  margin-bottom: 20px;
}

.summary-row {
  display: flex;
  justify-content: space-between;
  margin-bottom: 15px;
  font-size: 16px;
}

.total-price {
  font-size: 24px;
  font-weight: 600;
  color: #0071e3;
}

.checkout-button {
  width: 100%;
  margin-top: 20px;
  border-radius: 22px;
  height: 48px;
}

.empty-cart {
  margin-top: 60px;
  text-align: center;
}

.empty-cart-icon {
  font-size: 80px;
  margin-bottom: 20px;
  opacity: 0.3;
}

.empty-text {
  font-size: 18px;
  color: #1d1d1f;
  margin-bottom: 10px;
  font-weight: 500;
}

.empty-hint {
  font-size: 14px;
  color: #86868b;
  margin-bottom: 30px;
}

.go-shopping-btn {
  border-radius: 22px;
  padding: 12px 32px;
  font-size: 17px;
  margin-top: 20px;
}

@media (max-width: 768px) {
  .cart-content {
    grid-template-columns: 1fr;
  }
}
</style>

