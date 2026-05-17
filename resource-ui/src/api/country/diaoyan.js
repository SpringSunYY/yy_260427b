import request from '@/utils/request'

// 查询调研过程列表
export function listDiaoyan(query) {
  return request({
    url: '/country/diaoyan/list',
    method: 'get',
    params: query
  })
}

export function getDiaoyan(id) {
  return request({
    url: '/country/diaoyan/' + id,
    method: 'get'
  })
}

export function addDiaoyan(data) {
  return request({
    url: '/country/diaoyan',
    method: 'post',
    data: data
  })
}

export function updateDiaoyan(data) {
  return request({
    url: '/country/diaoyan',
    method: 'put',
    data: data
  })
}

export function delDiaoyan(id) {
  return request({
    url: '/country/diaoyan/' + id,
    method: 'delete'
  })
}
