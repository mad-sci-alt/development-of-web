import request from './request'

export const jobTransferApi = {
  getList(params) {
    return request({
      url: '/job-transfers',
      method: 'get',
      params
    })
  },
  
  getById(id) {
    return request({
      url: `/job-transfers/${id}`,
      method: 'get'
    })
  },
  
  add(data) {
    return request({
      url: '/job-transfers',
      method: 'post',
      data
    })
  },
  
  getByEmployeeId(employeeId) {
    return request({
      url: `/job-transfers/employee/${employeeId}`,
      method: 'get'
    })
  }
}

