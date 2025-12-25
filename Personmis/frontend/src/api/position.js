import request from './request'

export const positionApi = {
  getAll() {
    return request({
      url: '/positions',
      method: 'get'
    })
  },
  
  getById(id) {
    return request({
      url: `/positions/${id}`,
      method: 'get'
    })
  },
  
  add(data) {
    return request({
      url: '/positions',
      method: 'post',
      data
    })
  },
  
  update(data) {
    return request({
      url: '/positions',
      method: 'put',
      data
    })
  },
  
  delete(id) {
    return request({
      url: `/positions/${id}`,
      method: 'delete'
    })
  }
}

