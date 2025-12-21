import api from './index'

export const getLowStockProducts = () => {
  return api.get('/admin/low-stock-products')
}

export const getStockThreshold = () => {
  return api.get('/admin/stock-threshold')
}

export const setStockThreshold = (threshold) => {
  return api.put('/admin/stock-threshold', { threshold })
}

export const updateProductPrice = (productId, price, reason) => {
  return api.put(`/admin/products/${productId}/price`, { price, reason })
}

