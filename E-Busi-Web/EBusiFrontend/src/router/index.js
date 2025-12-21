import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    // 打开程序直接跳转到首页
    {
      path: '/',
      name: 'home',
      component: HomeView,
      meta: { auth: true } // 首页不需要登录验证
    },
    // 用户相关路由
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/LoginView.vue'),
      meta: { auth: true } // 登录不需要验证权限
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/RegisterView.vue'),
      meta: { auth: true } // 注册不需要验证权限
    },
    {
      path: '/cart',
      name: 'cart',
      component: () => import('../views/CartView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/order/detail/:id',
      name: 'orderDetail',
      component: () => import('../views/OrderDetailView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    // 管理员相关路由
    {
      path: '/admin/login',
      name: 'adminLogin',
      component: () => import('../views/admin/AdminLoginView.vue'),
      meta: { auth: true } // 管理员登录不需要验证权限
    },
    {
      path: '/admin/selectGoods',
      name: 'adminSelectGoods',
      component: () => import('../views/admin/AdminSelectGoodsView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/addGoods',
      name: 'adminAddGoods',
      component: () => import('../views/admin/AdminAddGoodsView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/editGoods/:id',
      name: 'adminEditGoods',
      component: () => import('../views/admin/AdminEditGoodsView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/selectGoodsType',
      name: 'adminSelectGoodsType',
      component: () => import('../views/admin/AdminSelectGoodsTypeView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/addGoodsType',
      name: 'adminAddGoodsType',
      component: () => import('../views/admin/AdminAddGoodsTypeView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/editGoodsType/:id',
      name: 'adminEditGoodsType',
      component: () => import('../views/admin/AdminEditGoodsTypeView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/userList',
      name: 'adminUserList',
      component: () => import('../views/admin/AdminUserListView.vue'),
      meta: { auth: false } // 需要登录验证
    },
    {
      path: '/admin/orderList',
      name: 'adminOrderList',
      component: () => import('../views/admin/AdminOrderListView.vue'),
      meta: { auth: false } // 需要登录验证
    }
  ]
})

export default router

// ????
router.beforeEach((to, from, next) => {
  // ????????????
  const isLogin = window.sessionStorage.getItem('user') !== null
  
  // ????????????????:
  // auth: false ??????????
  // auth: true ??????????
  if (to.meta.auth === false && !isLogin) {
    // ??????????????????????
    next({ path: '/login', query: { redirect: to.fullPath } })
  } else {
    // ????????????????
    next()
  }
})