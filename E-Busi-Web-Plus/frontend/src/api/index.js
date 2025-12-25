import axios from 'axios'
import { ElMessage } from 'element-plus'
import store from '../store'

// 从环境变量获取API基础地址，开发环境使用代理，生产环境使用完整URL
const baseURL = import.meta.env.VITE_API_BASE_URL || '/api'

const api = axios.create({
  baseURL: baseURL,
  timeout: 10000
})

// 请求拦截器
api.interceptors.request.use(
  config => {
    const token = store.state.user.token
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器
api.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code === 200) {
      return res.data !== undefined ? res.data : res
    } else {
      // 登录失败时不显示错误消息，由页面自己处理
      const isLoginRequest = response.config?.url?.includes('/auth/login')
      if (!isLoginRequest) {
        ElMessage.error(res.message || '请求失败')
      }
      return Promise.reject(new Error(res.message || '请求失败'))
    }
  },
  error => {
    // HTTP状态码401（未授权），通常是token过期
    if (error.response?.status === 401 && error.response?.config?.url && !error.response.config.url.includes('/auth/login')) {
      store.dispatch('logout')
      ElMessage.error('登录已过期，请重新登录')
      window.location.href = '/login'
    } else if (error.response?.data?.message) {
      // 后端返回的错误消息
      ElMessage.error(error.response.data.message)
    } else {
      ElMessage.error(error.message || '网络错误')
    }
    return Promise.reject(error)
  }
)

export default api

