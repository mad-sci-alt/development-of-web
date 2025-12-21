import api from './index'

export const login = (username, password) => {
  return api.post('/auth/login', { username, password })
}

export const register = (userData) => {
  return api.post('/auth/register', userData)
}

