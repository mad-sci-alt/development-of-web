<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { apiService } from '../services/api'
import { useStore } from 'vuex'

const router = useRouter()
const route = useRoute()
const store = useStore()

const dialogVisible = ref(true)
const loadingbut = ref(false)
const loadingbuttext = ref('登录')
const loginFormRef = ref(null)

const loginForm = reactive({
  username: '',
  password: ''
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const login = async () => {
  try {
    // ????
    if (!loginForm.username || !loginForm.password) {
      ElMessage.warning('请输入用户名和密码')
      return
    }
    
    loadingbut.value = true
    loadingbuttext.value = '登录中...'
    
    // ????API???е??
    await apiService.user.login(loginForm.username, loginForm.password)
    
    // ?????????????
    store.commit('changeLogin', loginForm.username)
    ElMessage.success('登录成功')
    
    // ??????·????????/home
    let path = route.query.redirect
    router.replace({ path: path === '/' || path === undefined ? '/home' : path })
  } catch (error) {
    console.error('登录失败:', error)
    ElMessage.error(error.message || '登录失败，请检查网络或用户名密码')
  } finally {
    loadingbut.value = false
    loadingbuttext.value = '登录'
  }
}

const cancel = () => {
  loginForm.username = ''
  loginForm.password = ''
}

onMounted(() => {
  // ????????????洫??????????
  if (route.query.success) {
    ElMessage.success(route.query.success)
  }
})
</script>

<template>
  <div class="login-container">
    <el-dialog title="用户登录" v-model="dialogVisible" width="30%">
      <div class="box">
        <el-form ref="loginFormRef" :model="loginForm" :rules="rules" style="width:100%;" label-width="20%">
          <el-form-item label="用户名" prop="username">
            <el-input v-model="loginForm.username" placeholder="请输入用户名"></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="loginForm.password" type="password" placeholder="请输入密码"></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="login" :loading="loadingbut">{{ loadingbuttext }}</el-button>
            <el-button type="danger" @click="cancel">取消</el-button>
          </el-form-item>
        </el-form>
        <div style="text-align: center; margin-top: 24px; padding-top: 24px; border-top: 1px solid rgba(0, 0, 0, 0.1);">
          <span style="color: #86868b; font-size: 14px;">还没有账号?</span>
          <router-link to="/register" class="el-link" style="font-size: 14px; margin-left: 8px;">点击注册</router-link>
        </div>
      </div>
    </el-dialog>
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

.box {
  width: 100%;
  height: 100%;
}
</style>