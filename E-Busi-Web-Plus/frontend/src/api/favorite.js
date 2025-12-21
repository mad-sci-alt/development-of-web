import api from './index'

export const getFavorites = () => {
  return api.get('/favorites')
}

export const addFavorite = (data) => {
  return api.post('/favorites', data)
}

export const removeFavorite = (productId) => {
  return api.delete(`/favorites/${productId}`)
}

