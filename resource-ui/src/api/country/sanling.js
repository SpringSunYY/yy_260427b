import request from '@/utils/request'

// 查询三零创建列表
export function listSanling(query) {
  return request({
    url: '/village/threeZeros/list',
    method: 'get',
    params: query
  })
}

export function getSanling(id) {
  return request({
    url: '/village/threeZeros/getInfo?id=' + id,
    method: 'get'
  })
}

export function addSanling(data) {
  return request({
    url: '/village/threeZeros/add',
    method: 'post',
    data: data
  })
}

export function updateSanling(data) {
  return request({
    url: '/village/threeZeros/update',
    method: 'post',
    data: data
  })
}

export function delSanling(id) {
  return request({
    url: '/village/threeZeros/remove?ids=' + id,
    method: 'post'
  })
}
