import request from '@/utils/request'

// 查询运营管理列表
export function listOperation(query) {
  return request({
    url: '/operation/list',
    method: 'get',
    params: query
  })
}

export function getOperation(id) {
  return request({
    url: '/operation/' + id,
    method: 'get'
  })
}

export function addOperation(data) {
  return request({
    url: '/operation',
    method: 'post',
    data: data
  })
}

export function updateOperation(data) {
  return request({
    url: '/operation',
    method: 'put',
    data: data
  })
}

export function delOperation(id) {
  return request({
    url: '/operation/' + id,
    method: 'delete'
  })
}
