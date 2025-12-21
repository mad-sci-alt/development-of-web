import api from './index'

export const getCart = () => {
  return api.get('/cart')
}

export const addToCart = (data) => {
  return api.post('/cart', data)
}

export const deleteCartItem = (id) => {
  return api.delete(`/cart/${id}`)
}

