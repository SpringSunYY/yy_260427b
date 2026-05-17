import request from '@/utils/request'

// 查询三零创建列表
export function listSanling(query) {
  return request({
    url: '/country/sanling/list',
    method: 'get',
    params: query
  })
}

export function getSanling(id) {
  return request({
    url: '/country/sanling/' + id,
    method: 'get'
  })
}

export function addSanling(data) {
  return request({
    url: '/country/sanling',
    method: 'post',
    data: data
  })
}

export function updateSanling(data) {
  return request({
    url: '/country/sanling',
    method: 'put',
    data: data
  })
}

export function delSanling(id) {
  return request({
    url: '/country/sanling/' + id,
    method: 'delete'
  })
}
