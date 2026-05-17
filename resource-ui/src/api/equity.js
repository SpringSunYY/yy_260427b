import request from '@/utils/request'

// 查询产权管理列表
export function listEquity(query) {
  return request({
    url: '/equity/list',
    method: 'get',
    params: query
  })
}

export function getEquity(id) {
  return request({
    url: '/equity/' + id,
    method: 'get'
  })
}

export function addEquity(data) {
  return request({
    url: '/equity',
    method: 'post',
    data: data
  })
}

export function updateEquity(data) {
  return request({
    url: '/equity',
    method: 'put',
    data: data
  })
}

export function delEquity(id) {
  return request({
    url: '/equity/' + id,
    method: 'delete'
  })
}
