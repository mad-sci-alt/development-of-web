<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { apiService } from '../../services/api'
import { ElMessage, ElMessageBox } from 'element-plus'

const router = useRouter()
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

const fetchGoodsTypes = async () => {
  loading.value = true
  try {
    const data = await apiService.admin.goodsType.list()
    goodsTypes.value = data
  } catch (error) {
    console.error('Failed to fetch goods types:', error)
    ElMessage.warning('无法连接到服务器，显示模拟商品类型数据')
    goodsTypes.value = mockGoodsTypes
  } finally {
    loading.value = false
  }
}

const addGoodsType = () => {
  router.push('/admin/addGoodsType')
}

const editGoodsType = (id) => {
  router.push(`/admin/editGoodsType/${id}`)
}

const deleteGoodsType = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这个商品类型吗？', '确认删除', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await apiService.admin.goodsType.delete(id)
    // 更新商品类型列表
    fetchGoodsTypes()
    ElMessage.success('商品类型删除成功')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to delete goods type:', error)
      ElMessage.warning('无法连接到服务器，使用本地删除')
      // 本地删除
      goodsTypes.value = goodsTypes.value.filter(type => type.id !== id)
      ElMessage.success('商品类型删除成功')
    }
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
            <a class="navbar-brand" href="#">???????</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link">???????</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link active">???????</router-link></li>
                <li><router-link to="/admin/userList" class="nav-link">???????</router-link></li>
                <li><router-link to="/admin/orderList" class="nav-link">????????</router-link></li>
            </ul>
            <div>
                <a href="/admin/logout" class="apple-button apple-button-outline" style="font-size: 12px; padding: 6px 12px; color: #ffffff; border-color: rgba(255, 255, 255, 0.3);">???</a>
            </div>
        </div>
    </nav>

    <div class="apple-section apple-fade-in">
        <div class="apple-container">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 32px; flex-wrap: wrap; gap: 16px;">
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">??????????</h2>
                <button class="apple-button" @click="addGoodsType">??????????</button>
            </div>

            <div class="apple-card">
                <table class="apple-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>????????</th>
                            <th>????</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="type in goodsTypes" :key="type.id">
                            <td>{{ type.id }}</td>
                            <td>{{ type.typename }}</td>
                            <td>
                                <button class="apple-button apple-btn-sm apple-btn-warning" style="margin-right: 8px;" @click="editGoodsType(type.id)">??</button>
                                <button class="apple-button apple-btn-sm apple-btn-danger" @click="deleteGoodsType(type.id)">???</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <footer class="apple-footer">
        <div class="apple-footer-content">
            <p>Copyright ? 2025 E-Busi-Web. All rights reserved.</p>
            <p>????????麽 | ???????zsh421023@gmail.com</p>
        </div>
    </footer>
  </div>
</template>