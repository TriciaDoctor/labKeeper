import request from '@/utils/request'

export function getStockOuts(params) {
  return request({ url: '/stock-out', method: 'get', params })
}

export function getStockOutById(id) {
  return request({ url: `/stock-out/${id}`, method: 'get' })
}

export function createStockOut(data) {
  return request({ url: '/stock-out', method: 'post', data })
}

export function deleteStockOut(id) {
  return request({ url: `/stock-out/${id}`, method: 'delete' })
}
