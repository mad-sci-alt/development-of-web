<template>
  <div class="admin-users">
    <h1>用户管理</h1>
    <el-card>
      <el-table :data="users" style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="email" label="邮箱" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="role" label="角色" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.role === 'ADMIN' ? 'danger' : 'primary'">
              {{ scope.row.role === 'ADMIN' ? '管理员' : '用户' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="注册时间" width="180">
          <template #default="scope">
            {{ formatDate(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="scope">
            <el-button
              type="danger"
              size="small"
              @click="deleteUser(scope.row.id)"
              :disabled="scope.row.role === 'ADMIN'"
            >
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getAllUsers, deleteUser as deleteUserApi } from '../../api/user'

export default {
  name: 'AdminUsers',
  setup() {
    const users = ref([])
    const loading = ref(false)
    
    const loadUsers = async () => {
      loading.value = true
      try {
        const response = await getAllUsers()
        console.log('用户列表响应:', response) // 调试用
        // API拦截器已经处理了响应，直接使用返回的数据
        users.value = Array.isArray(response) ? response : []
        if (users.value.length === 0) {
          console.warn('用户列表为空')
        }
      } catch (error) {
        ElMessage.error('加载用户列表失败: ' + (error.message || '未知错误'))
        console.error('加载用户失败:', error)
        users.value = []
      } finally {
        loading.value = false
      }
    }
    
    const deleteUser = async (id) => {
      try {
        await ElMessageBox.confirm('确定要删除这个用户吗？删除后无法恢复！', '警告', {
          type: 'warning',
          confirmButtonText: '确定删除',
          cancelButtonText: '取消'
        })
        await deleteUserApi(id)
        ElMessage.success('删除成功')
        loadUsers()
      } catch (error) {
        if (error !== 'cancel') {
          ElMessage.error('删除失败')
          console.error('删除用户失败:', error)
        }
      }
    }
    
    const formatDate = (date) => {
      if (!date) return ''
      return new Date(date).toLocaleString('zh-CN')
    }
    
    onMounted(() => {
      loadUsers()
    })
    
    return {
      users,
      loading,
      deleteUser,
      formatDate
    }
  }
}
</script>

<style scoped>
.admin-users {
  padding: 20px;
}

h1 {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 20px;
}
</style>

