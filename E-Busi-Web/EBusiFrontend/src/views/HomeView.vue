<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const goodsList = ref([])

const fetchGoods = async () => {
  try {
    const response = await axios.get('/', { headers: { Accept: 'application/json' } })
    goodsList.value = response.data
  } catch (error) {
    console.error('Error fetching goods:', error)
  }
}

const addToCart = async (id) => {
  try {
    await axios.get(`/cart/add/${id}`, { headers: { Accept: 'application/json' } })
  } catch (error) {
    console.error('Error add to cart:', error)
  }
}

onMounted(() => {
  fetchGoods()
})
</script>

<template>
  <div>
    <nav class="apple-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="/">E-Shop</a>
            <ul class="nav-links">
                <li><router-link to="/" class="nav-link">首页</router-link></li>
            </ul>
            <div class="nav-actions">
                <router-link to="/cart" class="apple-button apple-button-outline" style="font-size: 12px; padding: 6px 12px;">购物车</router-link>
            </div>
        </div>
    </nav>

    <div class="apple-section apple-fade-in">
        <div class="apple-container">
            <h2 class="apple-section-title">最新产品</h2>
            
            <div style="display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 24px;">
                <div v-for="goods in goodsList" :key="goods.id" class="goods-card-apple">
                    <img :src="goods.image || '/images/default.png'" :alt="goods.goodsname" class="goods-image">
                    <div class="goods-content">
                        <div class="goods-type">{{ goods.typename }}</div>
                        <div class="goods-title">{{ goods.goodsname }}</div>
                        <div class="goods-description">{{ goods.description }}</div>
                        <div class="goods-price">?{{ goods.price }}</div>
                        <button class="apple-button" style="width: 100%; text-align: center;" @click="addToCart(goods.id)">加入购物车</button>
                    </div>
                </div>
            </div>
        </div>
    </div>
  </div>
</template>
