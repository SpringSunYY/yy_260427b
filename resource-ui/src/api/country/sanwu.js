import request from '@/utils/request'

// 查询三务公开列表
export function listSanwu(query) {
  return request({
    url: '/country/sanwu/list',
    method: 'get',
    params: query
  })
}

export function getSanwu(id) {
  return request({
    url: '/country/sanwu/' + id,
    method: 'get'
  })
}

export function addSanwu(data) {
  return request({
    url: '/country/sanwu',
    method: 'post',
    data: data
  })
}

export function updateSanwu(data) {
  return request({
    url: '/country/sanwu',
    method: 'put',
    data: data
  })
}

export function delSanwu(id) {
  return request({
    url: '/country/sanwu/' + id,
    method: 'delete'
  })
}
