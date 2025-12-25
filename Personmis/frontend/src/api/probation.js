import request from './request'

export const probationApi = {
  getList(params) {
    return request({
      url: '/probations',
      method: 'get',
      params
    })
  },
  
  getById(id) {
    return request({
      url: `/probations/${id}`,
      method: 'get'
    })
  },
  
  add(data) {
    return request({
      url: '/probations',
      method: 'post',
      data
    })
  },
  
  update(data) {
    return request({
      url: '/probations',
      method: 'put',
      data
    })
  },
  
  delete(id) {
    return request({
      url: `/probations/${id}`,
      method: 'delete'
    })
  },
  
  getByEmployeeId(employeeId) {
    return request({
      url: `/probations/employee/${employeeId}`,
      method: 'get'
    })
  }
}

