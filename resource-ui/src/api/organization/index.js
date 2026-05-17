import request from '@/utils/request'

// 查询单位列表
export function listQuanxian(query) {
  return request({
    url: '/organization/index/list',
    method: 'get',
    params: query
  })
}

export function getQuanxian(id) {
  return request({
    url: '/organization/index/' + id,
    method: 'get'
  })
}

export function addQuanxian(data) {
  return request({
    url: '/organization/index',
    method: 'post',
    data: data
  })
}

export function updateQuanxian(data) {
  return request({
    url: '/organization/index',
    method: 'put',
    data: data
  })
}

export function delQuanxian(id) {
  return request({
    url: '/organization/index/' + id,
    method: 'delete'
  })
}
