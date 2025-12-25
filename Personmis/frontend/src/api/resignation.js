import request from './request'

export const resignationApi = {
  getList(params) {
    return request({
      url: '/resignations',
      method: 'get',
      params
    })
  },
  
  getById(id) {
    return request({
      url: `/resignations/${id}`,
      method: 'get'
    })
  },
  
  process(data) {
    return request({
      url: '/resignations/process',
      method: 'post',
      data
    })
  }
}

