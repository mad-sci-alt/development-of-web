<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const cart = ref({ items: {} , totalAmount: 0 })
const msg = ref('')

const loadCart = async () => {
  const res = await axios.get('/cart', { headers: { Accept: 'application/json' } })
  cart.value = res.data
}

const updateItem = async (goodsId, quantity) => {
  const form = new URLSearchParams()
  form.append('goodsId', goodsId)
  form.append('quantity', quantity)
  const res = await axios.post('/cart/update', form, { headers: { Accept: 'application/json' } })
  cart.value = res.data
}

const removeItem = async (goodsId) => {
  const res = await axios.get(`/cart/remove/${goodsId}`, { headers: { Accept: 'application/json' } })
  cart.value = res.data
}

const checkout = async () => {
  const res = await axios.post('/order/checkout', null, { headers: { Accept: 'application/json' } })
  if (res.data && res.data.error) {
    msg.value = res.data.error
  } else {
    await loadCart()
  }
}

onMounted(loadCart)
</script>

<template>
  <div class="apple-container apple-section">
    <h2 class="apple-section-title">购物车</h2>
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
                <button class="apple-button apple-btn-sm apple-btn-danger" @click="removeItem(item.goods.id)">移除</button>
              </td>
            </tr>
          </tbody>
          <tfoot>
            <tr>
              <td colspan="3" style="text-align: right; font-weight: 600; font-size: 17px;">总计：</td>
              <td style="font-weight: 600; font-size: 21px; color: #0071e3;">?{{ cart.totalAmount }}</td>
              <td></td>
            </tr>
          </tfoot>
        </table>
      </div>
      <div style="text-align: right; margin-top: 32px;">
        <button class="apple-button" style="padding: 12px 32px; font-size: 17px;" @click="checkout">结算</button>
      </div>
    </div>
  </div>
</template>
