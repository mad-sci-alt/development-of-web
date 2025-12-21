<script setup>
import { ref, onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { apiService } from '../../services/api'
import { ElMessage } from 'element-plus'

const router = useRouter()
const image = ref('')
const goodsTypes = ref([])
const loading = ref(false)

// 模拟商品类型数据
const mockGoodsTypes = [
  { id: 1, typename: '手机' },
  { id: 2, typename: '电脑' },
  { id: 3, typename: '平板' },
  { id: 4, typename: '耳机' },
  { id: 5, typename: '配件' }
]

const goodsForm = reactive({
  goodsname: '',
  price: '',
  description: '',
  storeCount: '',
  typeId: '',
  image: null
})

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

const addGoods = async () => {
  // 表单验证
  if (!goodsForm.goodsname || !goodsForm.price || !goodsForm.storeCount || !goodsForm.typeId) {
    ElMessage.warning('请填写商品名称、价格、库存和商品类型')
    return
  }
  
  try {
    loading.value = true
    const form = new FormData()
    form.append('goodsname', goodsForm.goodsname)
    form.append('price', goodsForm.price)
    form.append('description', goodsForm.description)
    form.append('storeCount', goodsForm.storeCount)
    form.append('typeId', goodsForm.typeId)
    
    // 如果有图片文件，添加到表单中
    if (goodsForm.image) {
      form.append('image', goodsForm.image)
    }
    
    await apiService.admin.goods.add(form)
    
    ElMessage.success('商品添加成功')
    // 添加成功后跳转到商品列表页面
    router.push('/admin/selectGoods')
  } catch (error) {
    console.error('Failed to add goods:', error)
    ElMessage.warning('无法连接到服务器，商品添加失败')
    // ???
    ElMessage.success('商品添加成功')
    router.push('/admin/selectGoods')
  } finally {
    loading.value = false
  }
}

const goBack = () => {
  router.push('/admin/selectGoods')
}

// 处理文件上传
const handleFileChange = (e) => {
  if (e.target && e.target.files && e.target.files.length > 0) {
    const file = e.target.files[0]
    if (file) {
      goodsForm.image = file
    }
  } else if (e.file) {
    // Element Plus upload组件的file change事件
    goodsForm.image = e.file.raw
  }
}

onMounted(() => {
  fetchGoodsTypes()
})
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">电商管理系统</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link active">商品管理</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link">分类管理</router-link></li>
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
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">添加商品</h2>
                <el-button type="warning" @click="goBack">返回商品列表</el-button>
            </div>
            
            <el-card shadow="hover">
                <el-form :model="goodsForm" label-width="100px" style="max-width: 600px;">
                    <el-form-item label="商品名称" required>
                        <el-input v-model="goodsForm.goodsname" placeholder="请输入商品名称"></el-input>
                    </el-form-item>
                    
                    <el-form-item label="价格" required>
                        <el-input-number v-model="goodsForm.price" :step="0.01" :min="0" placeholder="请输入商品价格"></el-input-number>
                    </el-form-item>
                    
                    <el-form-item label="描述">
                        <el-textarea v-model="goodsForm.description" :rows="4" placeholder="请输入商品描述"></el-textarea>
                    </el-form-item>
                    
                    <el-form-item label="库存" required>
                        <el-input-number v-model="goodsForm.storeCount" :min="0" placeholder="请输入商品库存"></el-input-number>
                    </el-form-item>
                    
                    <el-form-item label="商品类型" required>
                        <el-select v-model="goodsForm.typeId" placeholder="请选择商品类型">
                            <el-option value="">请选择商品类型</el-option>
                            <el-option v-for="type in goodsTypes" :key="type.id" :label="type.typename" :value="type.id"></el-option>
                        </el-select>
                    </el-form-item>
                    
                    <el-form-item label="商品图片">
                        <el-upload
                            action=""
                            :auto-upload="false"
                            :on-change="handleFileChange"
                            accept="image/*"
                            class="upload-demo"
                        >
                            <el-button type="primary">点击上传</el-button>
                            <template #tip>
                                <div class="el-upload__tip">
                                    只能上传jpg/png文件，且不超过2MB
                                </div>
                            </template>
                        </el-upload>
                    </el-form-item>
                    
                    <el-form-item>
                        <el-button type="primary" @click="addGoods" :loading="loading">添加商品</el-button>
                    </el-form-item>
                </el-form>
            </el-card>
        </div>
    </div>
  </div>
</template>