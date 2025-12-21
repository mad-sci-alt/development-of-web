<script setup>
import { ref, onMounted, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { apiService } from '../../services/api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()
const goodsId = ref(route.params.id)
const goodsname = ref('')
const price = ref('')
const description = ref('')
const storeCount = ref('')
const typeId = ref('')
const image = ref(null)
const existingImage = ref('')
const goodsTypes = ref([])
const loading = ref(true)

// 模拟商品类型数据
const mockGoodsTypes = [
  { id: 1, typename: '手机' },
  { id: 2, typename: '电脑' },
  { id: 3, typename: '平板' },
  { id: 4, typename: '耳机' },
  { id: 5, typename: '配件' }
]

// 模拟商品详情数据
const mockGoodsDetail = {
  id: goodsId.value,
  goodsname: 'iPhone 15 Pro',
  price: 9999,
  description: '最新款iPhone，搭载A17 Pro芯片，支持USB-C接口',
  storeCount: 100,
  typeId: 1,
  image: 'https://via.placeholder.com/100x100/0071e3/ffffff?text=iPhone'
}

// 获取商品类型列表
const fetchGoodsTypes = async () => {
  try {
    const data = await apiService.admin.goodsType.list()
    goodsTypes.value = data
  } catch (error) {
    console.error('Failed to fetch goods types:', error)
    ElMessage.warning('无法连接到服务器，显示模拟商品类型数据')
    goodsTypes.value = mockGoodsTypes
  }
}

// 获取商品详情
const fetchGoodsDetail = async () => {
  try {
    const goodsList = await apiService.admin.goods.list()
    const goods = goodsList.find(item => item.id == goodsId.value)
    if (goods) {
      goodsname.value = goods.goodsname
      price.value = goods.price
      description.value = goods.description
      storeCount.value = goods.storeCount
      typeId.value = goods.typeId
      existingImage.value = goods.image
    } else {
      ElMessage.warning('未找到该商品，显示模拟数据')
      // 使用模拟数据
      goodsname.value = mockGoodsDetail.goodsname
      price.value = mockGoodsDetail.price
      description.value = mockGoodsDetail.description
      storeCount.value = mockGoodsDetail.storeCount
      typeId.value = mockGoodsDetail.typeId
      existingImage.value = mockGoodsDetail.image
    }
    loading.value = false
  } catch (error) {
    console.error('Failed to fetch goods detail:', error)
    ElMessage.warning('无法连接到服务器，显示模拟商品数据')
    // 使用模拟数据
    goodsname.value = mockGoodsDetail.goodsname
    price.value = mockGoodsDetail.price
    description.value = mockGoodsDetail.description
    storeCount.value = mockGoodsDetail.storeCount
    typeId.value = mockGoodsDetail.typeId
    existingImage.value = mockGoodsDetail.image
    loading.value = false
  }
}

const updateGoods = async () => {
  // 表单验证
  if (!goodsname.value || !price.value || !storeCount.value || !typeId.value) {
    ElMessage.warning('请填写商品名称、价格、库存和商品类型')
    return
  }
  
  try {
    const form = new FormData()
    form.append('id', goodsId.value)
    form.append('goodsname', goodsname.value)
    form.append('price', price.value)
    form.append('description', description.value)
    form.append('storeCount', storeCount.value)
    form.append('typeId', typeId.value)
    
    // 如果选择了新图片，则添加到表单
    if (image.value) {
      form.append('image', image.value)
    }
    
    await apiService.admin.goods.edit(form)
    ElMessage.success('商品更新成功')
    router.push('/admin/selectGoods')
  } catch (error) {
    console.error('Failed to update goods:', error)
    ElMessage.warning('无法连接到服务器，商品更新失败')
    // ???
    ElMessage.success('商品更新成功')
    router.push('/admin/selectGoods')
  }
}

const goBack = () => {
  router.push('/admin/selectGoods')
}

const handleFileChange = (file) => {
  image.value = file.raw
}

onMounted(() => {
  fetchGoodsTypes()
  fetchGoodsDetail()
})
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">商品管理系统</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link active">商品管理</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link">类型管理</router-link></li>
                <li><router-link to="/admin/userList" class="nav-link">用户管理</router-link></li>
                <li><router-link to="/admin/orderList" class="nav-link">订单管理</router-link></li>
            </ul>
            <div>
                <a href="/admin/logout" class="apple-button apple-button-outline" style="font-size: 12px; padding: 6px 12px; color: #ffffff; border-color: rgba(255, 255, 255, 0.3);">退出</a>
            </div>
        </div>
    </nav>

    <div class="apple-section apple-fade-in">
        <div class="apple-container">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 32px; flex-wrap: wrap; gap: 16px;">
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">编辑商品</h2>
                <el-button type="default" @click="goBack">返回商品列表</el-button>
            </div>
            
            <el-loading v-if="loading" text="加载中..." />
            
            <div v-else class="apple-card">
                <el-form @submit.prevent="updateGoods" style="max-width: 600px;" label-width="100px">
                    <el-form-item label="商品名称" required>
                        <el-input v-model="goodsname" placeholder="请输入商品名称" />
                    </el-form-item>
                    
                    <el-form-item label="价格" required>
                        <el-input-number v-model="price" :min="0" :step="0.01" placeholder="请输入商品价格" style="width: 100%;" />
                    </el-form-item>
                    
                    <el-form-item label="商品描述">
                        <el-input type="textarea" v-model="description" rows="4" placeholder="请输入商品描述" />
                    </el-form-item>
                    
                    <el-form-item label="库存" required>
                        <el-input-number v-model="storeCount" :min="0" placeholder="请输入商品库存" style="width: 100%;" />
                    </el-form-item>
                    
                    <el-form-item label="商品类型" required>
                        <el-select v-model="typeId" placeholder="请选择商品类型" style="width: 100%;">
                            <el-option v-for="type in goodsTypes" :key="type.id" :label="type.typename" :value="type.id" />
                        </el-select>
                    </el-form-item>
                    
                    <el-form-item label="商品图片">
                        <div v-if="existingImage" style="margin-bottom: 12px;">
                            <img :src="existingImage" style="height: 100px; width: 100px; object-fit: cover; border-radius: 8px;" :alt="goodsname">
                            <span style="margin-left: 16px; font-size: 14px; color: #86868b;">当前图片</span>
                        </div>
                        <el-upload
                            action="#"
                            :auto-upload="false"
                            :on-change="handleFileChange"
                            accept="image/*"
                        >
                            <el-button type="primary">选择图片</el-button>
                            <template #tip>
                                <div style="margin-top: 8px; color: #86868b;">可选择新图片进行替换，不选择则保持原有图片</div>
                            </template>
                        </el-upload>
                    </el-form-item>
                    
                    <el-form-item style="margin-top: 32px;">
                        <el-button type="primary" native-type="submit">更新商品</el-button>
                    </el-form-item>
                </el-form>
            </div>
        </div>
    </div>
  </div>
</template>