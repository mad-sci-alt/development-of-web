<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { apiService } from '../../services/api'
import { ElMessage, ElMessageBox } from 'element-plus'

const router = useRouter()
const goodsList = ref([])
const goodsname = ref('')
const loading = ref(false)

// 模拟商品数据
const mockGoodsList = [
  {
    id: 1,
    goodsname: 'iPhone 15 Pro',
    price: 9999,
    image: 'https://via.placeholder.com/50x50/0071e3/ffffff?text=iPhone',
    typename: '手机',
    storeCount: 100
  },
  {
    id: 2,
    goodsname: 'MacBook Air M3',
    price: 12999,
    image: 'https://via.placeholder.com/50x50/0071e3/ffffff?text=MacBook',
    typename: '电脑',
    storeCount: 50
  },
  {
    id: 3,
    goodsname: 'AirPods Pro 2',
    price: 1899,
    image: 'https://via.placeholder.com/50x50/0071e3/ffffff?text=AirPods',
    typename: '耳机',
    storeCount: 200
  }
]

const fetchGoods = async () => {
  loading.value = true
  try {
    const data = await apiService.admin.goods.list(goodsname.value)
    goodsList.value = data
  } catch (error) {
    console.error('Failed to fetch goods:', error)
    ElMessage.warning('无法连接到服务器，显示模拟商品数据')
    goodsList.value = mockGoodsList
  } finally {
    loading.value = false
  }
}

const addGoods = () => {
  router.push('/admin/addGoods')
}

const editGoods = (id) => {
  router.push(`/admin/editGoods/${id}`)
}

const deleteGoods = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这个商品吗？', '确认删除', { 
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await apiService.admin.goods.delete(id)
    // ????????????б?
    fetchGoods()
    ElMessage.success('商品删除成功')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to delete goods:', error)
      ElMessage.warning('无法连接到服务器，使用本地删除')
      // ???
      goodsList.value = goodsList.value.filter(item => item.id !== id)
      ElMessage.success('商品删除成功')
    }
  }
}

const searchGoods = () => {
  fetchGoods()
}

onMounted(() => {
  fetchGoods()
})
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">???????</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link active">???????</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link">???????</router-link></li>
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
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">???????</h2>
                <button class="apple-button" @click="addGoods">?????????</button>
            </div>
            
            <div style="margin-bottom: 24px;">
                <form @submit.prevent="searchGoods" style="display: flex; gap: 12px; max-width: 500px;">
                    <input class="apple-form-input" type="search" placeholder="???????" v-model="goodsname" style="flex: 1;">
                    <button class="apple-button" type="submit">????</button>
                </form>
            </div>

            <div class="apple-card">
                <table class="apple-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>??</th>
                            <th>????</th>
                            <th>???</th>
                            <th>????</th>
                            <th>???</th>
                            <th>????</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="goods in goodsList" :key="goods.id">
                            <td>{{ goods.id }}</td>
                            <td>
                                <img v-if="goods.image" :src="goods.image" style="height: 50px; width: 50px; object-fit: cover; border-radius: 8px;">
                                <span v-else style="color: #86868b; font-size: 12px;">????</span>
                            </td>
                            <td style="font-weight: 500;">{{ goods.goodsname }}</td>
                            <td>?{{ goods.price }}</td>
                            <td>{{ goods.typename }}</td>
                            <td>{{ goods.storeCount }}</td>
                            <td>
                                <button class="apple-button apple-btn-sm apple-btn-warning" style="margin-right: 8px;" @click="editGoods(goods.id)">??</button>
                                <button class="apple-button apple-btn-sm apple-btn-danger" @click="deleteGoods(goods.id)">???</button>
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