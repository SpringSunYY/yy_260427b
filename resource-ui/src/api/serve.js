import request from '@/utils/request'

// 查询便民服务列表
export function listServe(query) {
  return request({
    url: '/serve/list',
    method: 'get',
    params: query
  })
}

export function getServe(id) {
  return request({
    url: '/serve/' + id,
    method: 'get'
  })
}

export function addServe(data) {
  return request({
    url: '/serve',
    method: 'post',
    data: data
  })
}

export function updateServe(data) {
  return request({
    url: '/serve',
    method: 'put',
    data: data
  })
}

export function delServe(id) {
  return request({
    url: '/serve/' + id,
    method: 'delete'
  })
}
