import request from '@/utils/request'

// 查询系统账户列表
export function listQuanxian(query) {
  return request({
    url: '/organization/quanxian/list',
    method: 'get',
    params: query
  })
}

export function getQuanxian(id) {
  return request({
    url: '/organization/quanxian/' + id,
    method: 'get'
  })
}

export function addQuanxian(data) {
  return request({
    url: '/organization/quanxian',
    method: 'post',
    data: data
  })
}

export function updateQuanxian(data) {
  return request({
    url: '/organization/quanxian',
    method: 'put',
    data: data
  })
}

export function delQuanxian(id) {
  return request({
    url: '/organization/quanxian/' + id,
    method: 'delete'
  })
}
