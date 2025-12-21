import api from './index'

export const uploadFile = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  
  return api.post('/file/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

export const getStaticFileUrl = (filename) => {
  return `/api/static/${filename}`
}

