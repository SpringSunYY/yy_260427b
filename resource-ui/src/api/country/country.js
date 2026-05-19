import request from '@/utils/request'

// 查询思路总结列表
export function listCountry(query) {
  return request({
    url: '/village/thinking/list',
    method: 'get',
    params: query
  })
}

// 查询思路总结详细
export function getCountry(id) {
  return request({
    url: '/village/thinking/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增思路总结
export function addCountry(data) {
  return request({
    url: '/village/thinking/add',
    method: 'post',
    data: data
  })
}

// 修改思路总结
export function updateCountry(data) {
  return request({
    url: '/village/thinking/update',
    method: 'post',
    data: data
  })
}

// 删除思路总结
export function delCountry(id) {
  return request({
    url: '/village/thinking/remove?ids=' + id,
    method: 'post'
  })
}
