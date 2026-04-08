import request from '@/utils/request'

export function getConsumables(params) {
  return request({ url: '/consumables', method: 'get', params })
}

export function getConsumableById(id) {
  return request({ url: `/consumables/${id}`, method: 'get' })
}

export function createConsumable(data) {
  return request({ url: '/consumables', method: 'post', data })
}

export function updateConsumable(id, data) {
  return request({ url: `/consumables/${id}`, method: 'put', data })
}

export function deleteConsumable(id) {
  return request({ url: `/consumables/${id}`, method: 'delete' })
}
