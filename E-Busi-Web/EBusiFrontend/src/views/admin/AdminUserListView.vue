<script setup>
import { ref, onMounted } from 'vue'
import { apiService } from '../../services/api'
import { ElMessageBox, ElMessage } from 'element-plus'

const users = ref([])
const loading = ref(false)
const username = ref('')

// 模拟用户数据
const mockUsers = [
  {
    id: 1,
    username: 'user1',
    email: 'user1@example.com',
    phone: '13800138000',
    registerTime: new Date(Date.now() - 86400000).toISOString() // 昨天
  },
  {
    id: 2,
    username: 'user2',
    email: 'user2@example.com',
    phone: '13900139000',
    registerTime: new Date(Date.now() - 172800000).toISOString() // 前天
  },
  {
    id: 3,
    username: 'user3',
    email: 'user3@example.com',
    phone: '13700137000',
    registerTime: new Date(Date.now() - 259200000).toISOString() // 三天前
  }
]

const fetchUsers = async () => {
  loading.value = true
  try {
    const data = await apiService.admin.user.list(username.value)
    users.value = data
  } catch (error) {
    console.error('Failed to fetch users:', error)
    ElMessage.warning('无法连接到服务器，显示模拟用户数据')
    users.value = mockUsers
  } finally {
    loading.value = false
  }
}

const deleteUser = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这个用户吗？', '删除确认', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await apiService.admin.user.delete(id)
    // 删除成功后刷新用户列表
    fetchUsers()
    ElMessage.success('用户删除成功')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to delete user:', error)
      ElMessage.warning('无法连接到服务器，使用本地删除')
      // 本地删除
      users.value = users.value.filter(user => user.id !== id)
      ElMessage.success('用户删除成功')
    }
  }
}

const searchUsers = () => {
  fetchUsers()
}

onMounted(() => {
  fetchUsers()
})
</script>

<template>
  <div>
    <nav class="apple-admin-navbar">
        <div class="navbar-container">
            <a class="navbar-brand" href="#">电商平台后台管理</a>
            <ul class="nav-links">
                <li><router-link to="/admin/selectGoods" class="nav-link">商品管理</router-link></li>
                <li><router-link to="/admin/selectGoodsType" class="nav-link">商品类型管理</router-link></li>
                <li><router-link to="/admin/userList" class="nav-link active">用户管理</router-link></li>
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
                <h2 class="apple-section-title" style="text-align: left; margin: 0;">用户列表</h2>
                <form @submit.prevent="searchUsers" style="display: flex; gap: 12px; max-width: 300px;">
                    <input class="apple-form-input" type="search" placeholder="按用户名搜索" v-model="username" style="flex: 1;">
                    <button class="apple-button" type="submit">搜索</button>
                </form>
            </div>

            <div class="apple-card">
                <el-loading v-if="loading" text="加载中..." />
                <div v-else>
                <table class="apple-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>用户名</th>
                            <th>邮箱</th>
                            <th>电话</th>
                            <th>注册时间</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr v-for="user in users" :key="user.id">
                            <td>{{ user.id }}</td>
                            <td>{{ user.username }}</td>
                            <td>{{ user.email || '-' }}</td>
                            <td>{{ user.phone || '-' }}</td>
                            <td>{{ new Date(user.registerTime).toLocaleString() }}</td>
                            <td>
                                <button class="apple-button apple-btn-sm apple-btn-danger" @click="deleteUser(user.id)">删除</button>
                            </td>
                        </tr>
                        <tr v-if="users.length === 0">
                            <td colspan="6" style="text-align: center; padding: 60px 20px; color: #86868b;">
                                暂无用户数据
                            </td>
                        </tr>
                    </tbody>
                </table>
                </div>
            </div>
        </div>
    </div>

    <footer class="apple-footer">
        <div class="apple-footer-content">
            <p>Copyright ? 2025 E-Busi-Web. All rights reserved.</p>
            <p>项目维护 | 联系邮箱zsh421023@gmail.com</p>
        </div>
    </footer>
  </div>
</template>