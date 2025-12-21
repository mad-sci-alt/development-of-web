import api from './index'

export const getOrders = () => {
  return api.get('/orders')
}

export const getAllOrders = () => {
  return api.get('/orders/all')
}

export const createOrder = (data) => {
  return api.post('/orders', data)
}

export const payOrder = (id) => {
  return api.put(`/orders/${id}/pay`)
}

