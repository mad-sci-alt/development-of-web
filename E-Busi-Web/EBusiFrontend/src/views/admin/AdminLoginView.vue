<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { apiService } from '../../services/api'
import { useStore } from 'vuex'

const router = useRouter()
const store = useStore()
const loading = ref(false)
const loginForm = reactive({
  username: '',
  password: ''
})

const formRef = ref(null)
const rules = {
  username: [{ required: true, message: '请输入管理员用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入管理员密码', trigger: 'blur' }]
}

const login = async () => {
  // 表单验证
  if (!loginForm.username || !loginForm.password) {
    ElMessage.warning('请输入管理员用户名和密码')
    return
  }
  
  try {
    loading.value = true
    await apiService.admin.login(loginForm.username, loginForm.password)
    
    // 保存管理员登录状态
    store.commit('changeLogin', `admin_${loginForm.username}`)
    ElMessage.success('管理员登录成功')
    router.push('/admin/selectGoods')
  } catch (error) {
    console.error('Admin login failed:', error)
    ElMessage.error(error.message || '管理员登录失败，请检查网络或用户名密码')
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <div class="login-container">
    <el-card class="login-card" shadow="hover">
      <template #header>
        <div class="login-header">
          <h2>管理员登录</h2>
        </div>
      </template>
      
      <el-form :model="loginForm" label-width="80px" style="max-width: 400px;">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="loginForm.username" placeholder="请输入管理员用户名" required></el-input>
        </el-form-item>
        
        <el-form-item label="密码" prop="password">
          <el-input v-model="loginForm.password" type="password" placeholder="请输入管理员密码" required></el-input>
        </el-form-item>
        
        <el-form-item>
          <el-button type="primary" @click="login" :loading="loading" style="width: 100%;">登录</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f5f7fa;
}

.login-card {
  width: 400px;
  padding: 20px;
}

.login-header {
  text-align: center;
}
</style>