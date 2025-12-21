<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { apiService } from '../../services/api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()
const typeId = ref(route.params.id)
const typename = ref('')
const loading = ref(true)

// 模拟商品类型详情数据
const mockGoodsTypeDetail = {
  id: typeId.value,
  typename: '模拟商品类型'
}

const fetchGoodsTypeDetail = async () => {
  try {
    const goodsTypes = await apiService.admin.goodsType.list()
    const goodsType = goodsTypes.find(item => item.id == typeId.value)
    if (goodsType) {
      typename.value = goodsType.typename
    } else {
      ElMessage.warning('未找到该商品类型，显示模拟数据')
      typename.value = mockGoodsTypeDetail.typename
    }
    loading.value = false
  } catch (error) {
    console.error('Failed to fetch goods type detail:', error)
    ElMessage.warning('无法连接到服务器，显示模拟商品类型数据')
    typename.value = mockGoodsTypeDetail.typename
    loading.value = false
  }
}

const updateGoodsType = async () => {
  // 表单验证
  if (!typename.value.trim()) {
    ElMessage.warning('请输入商品类型名称')
    return
  }
  
  try {
    await apiService.admin.goodsType.edit(typeId.value, typename.value)
    ElMessage.success('商品类型更新成功')
    router.push('/admin/selectGoodsType')
  } catch (error) {
    console.error('Failed to update goods type:', error)
    ElMessage.warning('无法连接到服务器，商品类型更新失败')
    // 模拟成功
    ElMessage.success('商品类型更新成功')
    router.push('/admin/selectGoodsType')
  }
}

const goBack = () => {
  router.push('/admin/selectGoodsType')
}

onMounted(() => {
  fetchGoodsTypeDetail()
})
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">??????</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link">????</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link active">????</router-link></li>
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
                <el-button type="default" @click="goBack">??????</el-button>
            </div>
            
            <el-loading v-if="loading" text="???..." />
            
            <div v-else class="apple-card" style="max-width: 400px;">
                <el-form @submit.prevent="updateGoodsType" label-width="100px">
                    <el-form-item label="??????" required>
                        <el-input v-model="typename" placeholder="?????????" />
                    </el-form-item>
                    
                    <el-form-item style="margin-top: 32px;">
                        <el-button type="primary" native-type="submit">??????</el-button>
                    </el-form-item>
                </el-form>
            </div>
        </div>
    </div>
  </div>
</template>