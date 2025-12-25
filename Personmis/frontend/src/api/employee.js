import request from './request'

export const employeeApi = {
  getList(params) {
    return request({
      url: '/employees',
      method: 'get',
      params
    })
  },
  
  getById(id) {
    return request({
      url: `/employees/${id}`,
      method: 'get'
    })
  },
  
  add(data) {
    return request({
      url: '/employees',
      method: 'post',
      data
    })
  },
  
  update(data) {
    return request({
      url: '/employees',
      method: 'put',
      data
    })
  },
  
  delete(id) {
    return request({
      url: `/employees/${id}`,
      method: 'delete'
    })
  },
  
  getByStatus(status) {
    return request({
      url: `/employees/status/${status}`,
      method: 'get'
    })
  },
  
  getByDeptId(deptId) {
    return request({
      url: `/employees/dept/${deptId}`,
      method: 'get'
    })
  }
}

