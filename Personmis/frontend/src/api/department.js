import request from './request'

export const departmentApi = {
  // Get all departments
  getAll() {
    return request({
      url: '/departments',
      method: 'get'
    })
  },
  
  // Get department by id
  getById(id) {
    return request({
      url: `/departments/${id}`,
      method: 'get'
    })
  },
  
  // Add department
  add(data) {
    return request({
      url: '/departments',
      method: 'post',
      data
    })
  },
  
  // Update department
  update(data) {
    return request({
      url: '/departments',
      method: 'put',
      data
    })
  },
  
  // Delete department
  delete(id) {
    return request({
      url: `/departments/${id}`,
      method: 'delete'
    })
  },
  
  // Get departments by parent id
  getByParentId(parentId) {
    return request({
      url: `/departments/parent/${parentId}`,
      method: 'get'
    })
  }
}

