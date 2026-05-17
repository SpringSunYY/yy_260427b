import request from '@/utils/request'

// 查询企业列表
export function listQiye(query) {
  return request({
    url: '/village/business/list',
    method: 'get',
    params: query
  })
}

// 查询企业详细
export function getQiye(id) {
  return request({
    url: '/village/business/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增企业
export function addQiye(data) {
  return request({
    url: '/village/business/add',
    method: 'post',
    data: data
  })
}

// 修改企业
export function updateQiye(data) {
  return request({
    url: '/village/business/update',
    method: 'post',
    data: data
  })
}

// 删除企业
export function delQiye(id) {
  return request({
    url: '/village/business/remove?ids=' + id,
    method: 'post'
  })
}
