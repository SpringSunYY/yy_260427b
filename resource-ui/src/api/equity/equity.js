import request from '@/utils/request'

// 查询产权管理列表
export function listEquity(query) {
  return request({
    url: '/village/management/list',
    method: 'get',
    params: query
  })
}

// 查询产权管理详细
export function getEquity(id) {
  return request({
    url: '/village/management/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增产权管理
export function addEquity(data) {
  return request({
    url: '/village/management/add',
    method: 'post',
    data: data
  })
}

// 修改产权管理
export function updateEquity(data) {
  return request({
    url: '/village/management/update',
    method: 'post',
    data: data
  })
}

// 删除产权管理
export function delEquity(id) {
  return request({
    url: '/village/management/delete?ids=' + id,
    method: 'post'
  })
}
