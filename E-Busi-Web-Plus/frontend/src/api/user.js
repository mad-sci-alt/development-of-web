import api from './index'

export const getAllUsers = () => {
  return api.get('/admin/users')
}

export const deleteUser = (id) => {
  return api.delete(`/admin/users/${id}`)
}

