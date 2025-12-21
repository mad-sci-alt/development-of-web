<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { apiService } from '../../services/api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const typename = ref('')
const msg = ref('')
const loading = ref(false)

const addGoodsType = async () => {
  // 表单验证
  if (!typename.value.trim()) {
    ElMessage.warning('请输入商品类型名称')
    return
  }
  
  loading.value = true
  try {
    await apiService.admin.goodsType.add(typename.value)
    ElMessage.success('商品类型添加成功')
    // ????????????????
    router.push('/admin/selectGoodsType')
  } catch (error) {
    console.error('Failed to add goods type:', error)
    ElMessage.error(error.message || '商品类型添加失败，请检查网络')
  } finally {
    loading.value = false
  }
}

const goBack = () => {
  router.push('/admin/selectGoodsType')
}
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">????????</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link">????</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link active">??????</router-link></li>
                <li><router-link to="/admin/userList" class="nav-link">????</router-link></li>
                <li><router-link to="/admin/orderList" class="nav-link">????</router-link></li>
            </ul>
            <div>
                <a href="/admin/logout" class="apple-button apple-button-outline" style="font-size: 12px; padding: 6px 12px; color: #ffffff; border-color: rgba(255, 255, 255, 0.3);">??</a>
            </div>
        </div>
    </nav>

    <div class="apple-section apple-fade-in">
        <div class="apple-container">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 32px; flex-wrap: wrap; gap: 16px;">
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">??????</h2>
                <button class="apple-button apple-button-outline" @click="goBack">????????</button>
            </div>
            
            <div class="apple-card" style="max-width: 400px;">
                <div v-if="msg" class="apple-alert apple-alert-danger" style="margin-bottom: 24px;">
                    <span>{{ msg }}</span>
                </div>
                
                <form @submit.prevent="addGoodsType">
                    <div class="apple-form-group">
                        <label for="typename" class="apple-form-label">商品类型名称</label>
                        <input type="text" class="apple-form-input" id="typename" v-model="typename" required>
                    </div>
                    
                    <div class="apple-form-group" style="margin-top: 32px;">
                        <button type="submit" class="apple-button" :disabled="loading">添加商品类型</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
  </div>
</template>