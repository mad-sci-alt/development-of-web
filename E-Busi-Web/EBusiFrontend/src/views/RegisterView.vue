<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElForm, ElFormItem, ElInput, ElButton } from 'element-plus'
import { apiService } from '../services/api'

const router = useRouter()
const loading = ref(false)

// 表单数据
const registerForm = reactive({
  username: '',
  password: '',
  email: '',
  phone: ''
})

// 表单验证规则
const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度在 3 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ],
  phone: [
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ]
}

// 表单引用
const formRef = ref(null)

// 注册函数
const register = async () => {
  // 表单验证
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        await apiService.user.register(registerForm)
        ElMessage.success('注册成功，请登录')
        router.push({ path: '/login' })
      } catch (error) {
        console.error('注册失败:', error)
        ElMessage.error(error.message || '注册失败，请检查网络或输入信息')
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<template>
  <div class="register-page">
    <div class="apple-form apple-fade-in">
      <div class="apple-form-card">
        <h1 class="apple-form-title">用户注册</h1>
        
        <el-form
          ref="formRef"
          :model="registerForm"
          :rules="rules"
          label-position="top"
          @submit.prevent="register"
        >
          <el-form-item label="用户名" prop="username">
            <el-input v-model="registerForm.username" placeholder="请输入用户名" required></el-input>
          </el-form-item>
          
          <el-form-item label="密码" prop="password">
            <el-input type="password" v-model="registerForm.password" placeholder="请输入密码" required></el-input>
          </el-form-item>
          
          <el-form-item label="邮箱" prop="email">
            <el-input type="email" v-model="registerForm.email" placeholder="请输入邮箱地址"></el-input>
          </el-form-item>
          
          <el-form-item label="手机号" prop="phone">
            <el-input v-model="registerForm.phone" placeholder="请输入手机号码"></el-input>
          </el-form-item>
          
          <el-form-item style="margin-top: 32px;">
            <el-button type="primary" @click="register" :loading="loading" style="width: 100%;">注册</el-button>
          </el-form-item>
        </el-form>
        
        <div style="text-align: center; margin-top: 24px; padding-top: 24px; border-top: 1px solid rgba(0, 0, 0, 0.1);">
          <span style="color: #86868b; font-size: 14px;">已经有账号了?</span>
          <router-link to="/login" class="apple-link" style="font-size: 14px; margin-left: 8px;">点击登录</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.register-page {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f5f7fa;
}

.apple-form {
  width: 100%;
  max-width: 400px;
}

.apple-form-card {
  background-color: white;
  border-radius: 8px;
  padding: 40px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.apple-form-title {
  font-size: 28px;
  font-weight: 600;
  color: #1d1d1f;
  margin-bottom: 32px;
  text-align: center;
}

.apple-form-group {
  margin-bottom: 24px;
}

.apple-form-label {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  font-weight: 500;
  color: #1d1d1f;
}

.apple-form-input {
  width: 100%;
  padding: 12px;
  border: 1px solid #d2d2d7;
  border-radius: 4px;
  font-size: 14px;
}

.apple-form-input:focus {
  outline: none;
  border-color: #0071e3;
  box-shadow: 0 0 0 3px rgba(0, 113, 227, 0.1);
}

.apple-button {
  padding: 12px 16px;
  border-radius: 4px;
  font-size: 16px;
  font-weight: 500;
  text-decoration: none;
  cursor: pointer;
  border: none;
  display: inline-block;
}

.apple-button {
  background-color: #0071e3;
  color: white;
}

.apple-button:hover {
  background-color: #0077ed;
}

.apple-alert {
  padding: 12px;
  border-radius: 4px;
  margin-bottom: 24px;
  font-size: 14px;
}

.apple-alert-danger {
  background-color: #ffebee;
  color: #c62828;
  border: 1px solid #ef5350;
}

.apple-link {
  color: #0071e3;
  text-decoration: none;
}

.apple-link:hover {
  text-decoration: underline;
}
</style>