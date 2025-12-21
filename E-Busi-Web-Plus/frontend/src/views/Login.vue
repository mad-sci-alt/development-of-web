<template>
  <div class="login-page">
    <div class="login-container">
      <div class="login-card apple-card">
        <h1 class="login-title">登录</h1>
        <el-form :model="form" :rules="rules" ref="formRef" class="login-form">
          <el-form-item prop="username">
            <el-input
              v-model="form.username"
              placeholder="用户名"
              size="large"
              prefix-icon="User"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input
              v-model="form.password"
              type="password"
              placeholder="密码"
              size="large"
              prefix-icon="Lock"
              @keyup.enter="handleLogin"
            />
          </el-form-item>
          <el-form-item>
            <el-button
              type="primary"
              size="large"
              class="login-button"
              :loading="loading"
              @click="handleLogin"
            >
              登录
            </el-button>
          </el-form-item>
        </el-form>
        <div class="login-footer">
          <span>还没有账号？</span>
          <router-link to="/register" class="register-link">立即注册</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useStore } from 'vuex'
import { ElMessage } from 'element-plus'
import { login } from '../api/auth'

export default {
  name: 'Login',
  setup() {
    const router = useRouter()
    const store = useStore()
    const formRef = ref(null)
    const loading = ref(false)
    
    const form = reactive({
      username: '',
      password: ''
    })
    
    const rules = {
      username: [
        { required: true, message: '请输入用户名', trigger: 'blur' }
      ],
      password: [
        { required: true, message: '请输入密码', trigger: 'blur' }
      ]
    }
    
    const handleLogin = async () => {
      if (!formRef.value) return
      
      await formRef.value.validate(async (valid) => {
        if (valid) {
          loading.value = true
          try {
            const data = await login(form.username, form.password)
            console.log('登录返回数据:', data) // 调试用
            
            if (data && data.token && data.user) {
              const { token, user } = data
              console.log('登录成功，用户信息:', user)
              console.log('用户角色:', user.role)
              
              store.dispatch('login', { token, userInfo: user })
              
              // 等待store更新完成
              setTimeout(() => {
                const currentRole = store.getters.userRole
                console.log('Store中的角色:', currentRole)
                
                ElMessage.success('登录成功')
                
                // 根据用户角色跳转（不区分大小写）
                if (user.role && user.role.toUpperCase() === 'ADMIN') {
                  console.log('跳转到管理员后台')
                  router.push('/admin').catch(err => {
                    console.error('路由跳转错误:', err)
                  })
                } else {
                  console.log('跳转到首页')
                  router.push('/').catch(err => {
                    console.error('路由跳转错误:', err)
                  })
                }
              }, 100)
            } else {
              ElMessage.error('登录失败，返回数据格式错误')
            }
          } catch (error) {
            console.error('登录错误:', error) // 调试用
            const errorMessage = error.message || '登录失败，请检查用户名和密码'
            ElMessage.error(errorMessage)
          } finally {
            loading.value = false
          }
        }
      })
    }
    
    return {
      form,
      rules,
      formRef,
      loading,
      handleLogin
    }
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-container {
  width: 100%;
  max-width: 400px;
  padding: 20px;
}

.login-card {
  padding: 40px;
}

.login-title {
  font-size: 32px;
  font-weight: 600;
  text-align: center;
  margin-bottom: 30px;
  color: #1d1d1f;
}

.login-form {
  margin-top: 30px;
}

.login-button {
  width: 100%;
  border-radius: 22px;
  height: 48px;
  font-size: 17px;
}

.login-footer {
  text-align: center;
  margin-top: 20px;
  color: #86868b;
}

.register-link {
  color: #0071e3;
  text-decoration: none;
  margin-left: 5px;
}

.register-link:hover {
  text-decoration: underline;
}
</style>

