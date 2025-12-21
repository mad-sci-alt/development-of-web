import axios from 'axios'

// ????axios???
const api = axios.create({
  baseURL: '/api', // ??????????API????
  timeout: 10000,
  headers: {
    'Accept': 'application/json',
    'Content-Type': 'application/json;charset=utf-8'
  }
})

// ??????????
api.interceptors.request.use(
  config => {
    // ??????????????token????????
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

// ?????????
api.interceptors.response.use(
  response => {
    // axios??????response.data??????
    return response.data
  },
  error => {
    console.error('API Error:', error)
    // ?????????????????????
    let errorMessage = '????????????'
    if (error.response) {
      // ????HTTP??????
      switch (error.response.status) {
        case 400:
          errorMessage = '??????'
          break
        case 401:
          errorMessage = '?????????'
          break
        case 403:
          errorMessage = '????'
          break
        case 404:
          errorMessage = '????????'
          break
        case 500:
          errorMessage = '???????'
          break
        case 502:
          errorMessage = '????'
          break
        case 503:
          errorMessage = '?????'
          break
        case 504:
          errorMessage = '????'
          break
        default:
          errorMessage = `???? (${error.response.status})`
      }
    } else if (error.request) {
      // ?????????????
      errorMessage = '????????????????'
    }
    return Promise.reject({ message: errorMessage, originalError: error })
  }
)

// ????API????
export const apiService = {
  // ??????API
  user: {
    login: (username, password) => {
      const form = new URLSearchParams()
      form.append('username', username)
      form.append('password', password)
      return api.post('/login', form)
    },
    register: (user) => {
      const form = new URLSearchParams()
      form.append('username', user.username)
      form.append('password', user.password)
      form.append('email', user.email)
      form.append('phone', user.phone)
      return api.post('/register', form)
    },
    logout: () => api.get('/logout')
  },
  
  // ??????API
  goods: {
    list: (goodsname = '') => api.get('/goods?goodsname=' + goodsname),
    addToCart: (id) => api.post(`/cart/add/${id}`)
  },
  
  // ???????API
  cart: {
    list: () => api.get('/cart'),
    update: (goodsId, quantity) => {
      const form = new URLSearchParams()
      form.append('goodsId', goodsId)
      form.append('quantity', quantity)
      return api.post('/cart/update', form)
    },
    remove: (goodsId) => api.delete(`/cart/remove/${goodsId}`),
    checkout: () => api.post('/order/checkout')
  },
  
  // ???????API
  order: {
    list: () => api.get('/order/myOrders'),
    detail: (id) => api.get(`/order/detail/${id}`)
  },
  
  // ????????API
  admin: {
    login: (username, password) => {
      const form = new URLSearchParams()
      form.append('username', username)
      form.append('password', password)
      return api.post('/admin/login', form)
    },
    logout: () => api.post('/admin/logout'),
    
    // ???????????API
    goods: {
      list: (goodsname = '') => api.get(`/admin/goods?goodsname=${goodsname}`),
      add: (formData) => api.post('/admin/goods', formData, {
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      }),
      edit: (formData) => api.post('/admin/goods', formData, {
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      }),
      delete: (id) => api.delete(`/admin/goods/${id}`)
    },
    
    // ???????????????API
    goodsType: {
      list: () => api.get('/admin/goodsTypes'),
      add: (typename) => {
        return api.post('/admin/goodsTypes', { typename })
      },
      edit: (id, typename) => {
        return api.post('/admin/goodsTypes', { id, typename })
      },
      delete: (id) => api.delete(`/admin/goodsTypes/${id}`)
    },
    
    // ???????????API
    user: {
      list: (username = '') => api.get(`/admin/users?username=${username}`),
      delete: (id) => api.delete(`/admin/users/${id}`)
    },
    
    // ????????????API
    order: {
      list: () => api.get('/admin/orders'),
      updateStatus: (id, status) => api.put(`/admin/orders/${id}/status?status=${status}`)
    }
  }
}

export default apiService