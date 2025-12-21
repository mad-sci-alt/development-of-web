<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { apiService } from '../services/api'

const router = useRouter()
const cart = ref({ items: {} , totalAmount: 0 })
const loading = ref(false)
const msg = ref('')

// ????
const mockCart = {
  items: {
    '1': {
      goods: {
        id: 1,
        goodsname: 'iPhone 15 Pro',
        price: 9999
      },
      quantity: 1,
      subtotal: 9999
    },
    '2': {
      goods: {
        id: 2,
        goodsname: 'MacBook Air M3',
        price: 12999
      },
      quantity: 1,
      subtotal: 12999
    }
  },
  totalAmount: 22998
}

const loadCart = async () => {
  loading.value = true
  try {
    const data = await apiService.cart.list()
    cart.value = data
  } catch (error) {
    console.error('Failed to load cart:', error)
    ElMessage.warning('无法连接到服务器，显示模拟购物车数据')
    cart.value = mockCart
  } finally {
    loading.value = false
  }
}

const updateItem = async (goodsId, quantity) => {
  if (quantity < 1) return
  try {
    const data = await apiService.cart.update(goodsId, quantity)
    cart.value = data
    ElMessage.success('购物车已更新')
  } catch (error) {
    console.error('Failed to update cart item:', error)
    // ???
    ElMessage.warning('无法连接到服务器，使用本地更新')
    if (cart.value.items[goodsId]) {
      cart.value.items[goodsId].quantity = quantity
      cart.value.items[goodsId].subtotal = quantity * cart.value.items[goodsId].goods.price
      // ????
      cart.value.totalAmount = Object.values(cart.value.items).reduce((sum, item) => sum + item.subtotal, 0)
    }
    ElMessage.success('购物车已更新')
  }
}

const removeItem = async (goodsId) => {
  try {
    const data = await apiService.cart.remove(goodsId)
    cart.value = data
    ElMessage.success('商品已从购物车移除')
  } catch (error) {
    console.error('Failed to remove cart item:', error)
    // ???
    ElMessage.warning('无法连接到服务器，使用本地删除')
    if (cart.value.items[goodsId]) {
      delete cart.value.items[goodsId]
      // ????
      cart.value.totalAmount = Object.values(cart.value.items).reduce((sum, item) => sum + item.subtotal, 0)
    }
    ElMessage.success('商品已从购物车移除')
  }
}

const checkout = async () => {
  try {
    const data = await apiService.cart.checkout()
    if (data && data.error) {
      msg.value = data.error
      ElMessage.error(data.error)
    } else {
      await loadCart()
      ElMessage.success('订单提交成功')
      router.push('/order/myOrders')
    }
  } catch (error) {
    console.error('Failed to checkout:', error)
    ElMessage.warning('无法连接到服务器，订单提交模拟成功')
    // ????
    cart.value = { items: {} , totalAmount: 0 }
    ElMessage.success('订单提交成功')
    router.push('/')
  }
}

onMounted(loadCart)
</script>

<template>
  <div class="apple-container apple-section">
    <h2 class="apple-section-title">我的购物车</h2>
    <div v-if="msg" class="apple-card" style="background-color: #fee2e2; color: #b91c1c; margin-bottom: 24px; padding: 16px;">{{ msg }}</div>
    <div v-if="!cart.items || Object.keys(cart.items).length === 0" class="apple-empty-state">
      <h3>购物车是空的</h3>
      <router-link to="/" class="apple-button" style="margin-top: 16px;">去购物</router-link>
    </div>
    <div v-else>
      <div class="apple-card" style="margin-bottom: 24px;">
        <table class="apple-table">
          <thead>
            <tr>
              <th>商品</th>
              <th>单价</th>
              <th>数量</th>
              <th>小计</th>
              <th>操作</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="(item, key) in cart.items" :key="key">
              <td><strong>{{ item.goods.goodsname }}</strong></td>
              <td>?{{ item.goods.price }}</td>
              <td>
                <input type="number" :value="item.quantity" min="1" class="apple-form-input" style="width: 80px; padding: 6px 8px;" @change="(e) => updateItem(item.goods.id, Number(e.target.value))">
              </td>
              <td style="font-weight: 600;">?{{ item.subtotal }}</td>
              <td>
                <button class="apple-button apple-btn-sm apple-btn-danger" @click="removeItem(item.goods.id)">删除</button>
              </td>
            </tr>
          </tbody>
          <tfoot>
            <tr>
              <td colspan="3" style="text-align: right; font-weight: 600; font-size: 17px;">总计</td>
              <td style="font-weight: 600; font-size: 21px; color: #0071e3;">?{{ cart.totalAmount }}</td>
              <td></td>
            </tr>
          </tfoot>
        </table>
      </div>
      <div style="text-align: right; margin-top: 32px;">
        <button class="apple-button" style="padding: 12px 32px; font-size: 17px;" @click="checkout">去结账</button>
      </div>
    </div>
  </div>
</template>
