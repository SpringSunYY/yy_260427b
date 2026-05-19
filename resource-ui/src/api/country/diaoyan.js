import request from '@/utils/request'

// 查询调研过程列表
export function listDiaoyan(query) {
  return request({
    url: '/village/research/list',
    method: 'get',
    params: query
  })
}

export function getDiaoyan(id) {
  return request({
    url: '/village/research/getInfo?id=' + id,
    method: 'get'
  })
}

export function addDiaoyan(data) {
  return request({
    url: '/village/research/add',
    method: 'post',
    data: data
  })
}

export function updateDiaoyan(data) {
  return request({
    url: '/village/research/update',
    method: 'post',
    data: data
  })
}

export function delDiaoyan(id) {
  return request({
    url: '/village/research/remove?ids=' + id,
    method: 'post'
  })
}
