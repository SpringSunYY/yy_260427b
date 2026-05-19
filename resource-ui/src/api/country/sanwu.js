import request from '@/utils/request'

// 查询三务公开列表
export function listSanwu(query) {
  return request({
    url: '/village/workOpen/list',
    method: 'get',
    params: query
  })
}

export function getSanwu(id) {
  return request({
    url: '/village/workOpen/getInfo?id=' + id,
    method: 'get'
  })
}

export function addSanwu(data) {
  return request({
    url: '/village/workOpen/add',
    method: 'post',
    data: data
  })
}

export function updateSanwu(data) {
  return request({
    url: '/village/workOpen/update',
    method: 'post',
    data: data
  })
}

export function delSanwu(id) {
  return request({
    url: '/village/workOpen/remove?ids=' + id,
    method: 'post'
  })
}
