import request from './request'

export const reportApi = {
  getNewEmployees(params) {
    return request({
      url: '/reports/new-employees',
      method: 'get',
      params
    })
  },
  
  getResignedEmployees(params) {
    return request({
      url: '/reports/resigned-employees',
      method: 'get',
      params
    })
  },
  
  getJobTransfers(params) {
    return request({
      url: '/reports/job-transfers',
      method: 'get',
      params
    })
  }
}

