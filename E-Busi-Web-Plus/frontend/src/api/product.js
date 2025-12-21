import api from './index'

export const getProducts = (params = {}) => {
  // 如果有关键词，使用name参数进行模糊查询
  if (params.keyword) {
    params.name = params.keyword
    delete params.keyword
  }
  return api.get('/products', { params })
}

export const getProduct = (id) => {
  return api.get(`/products/${id}`)
}

export const createProduct = (data) => {
  return api.post('/products', data)
}

export const updateProduct = (id, data) => {
  return api.put(`/products/${id}`, data)
}

export const deleteProduct = (id) => {
  return api.delete(`/products/${id}`)
}

