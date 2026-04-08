import request from '@/utils/request'

export function getStockIns(params) {
  return request({ url: '/stock-in', method: 'get', params })
}

export function getStockInById(id) {
  return request({ url: `/stock-in/${id}`, method: 'get' })
}

export function createStockIn(data) {
  return request({ url: '/stock-in', method: 'post', data })
}

export function deleteStockIn(id) {
  return request({ url: `/stock-in/${id}`, method: 'delete' })
}
