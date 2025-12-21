import api from './index'

export const getPriceHistory = (productId) => {
  return api.get(`/price-history/product/${productId}`)
}

