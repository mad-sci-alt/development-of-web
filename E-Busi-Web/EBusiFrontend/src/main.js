import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import router from './router'
import store from './store'
import installElementPlus from './plugins/element'
import axios from 'axios'
import { ElMessage } from 'element-plus'

// 配置axios的baseURL，这里使用相对路径，也可以使用绝对路径
axios.defaults.baseURL = '/api' // 假设后端API路径为/api

// 创建Vue应用实例
const app = createApp(App)

// 全局注册axios，之后可在其他组件中通过 this.$axios 发送数据
app.config.globalProperties.$axios = axios

// 安装插件
app.use(router)
app.use(store)
installElementPlus(app)

// 路由守卫，验证是否登录
router.beforeEach((to, from, next) => {
  // 如果路由需要验证
  if (!to.matched.some(m => m.meta.auth)) {
    // 对路由进行验证
    if (store.state.isLogin == '0') {
      ElMessage.warning('您没有登录，无权访问！')
      // 未登录则跳转到登陆界面，query:{ redirect: to.fullPath}表示把当前路由信息传递过去方便登录后跳转回来；
      next({
        path: '/login',
        query: { redirect: to.fullPath }
      })
    } else {
      // 已经登陆
      next() // 正常跳转到设置好的页面
    }
  } else {
    next()
  }
})

// 挂载应用
app.mount('#app')