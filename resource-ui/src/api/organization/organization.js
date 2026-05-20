import request from '@/utils/request'

// 查询党组织信息列表
export function listOrganization(query) {
  return request({
    url: '/system/company/list',
    method: 'get',
    params: query
  })
}

// 查询党组织信息详细
export function getOrganization(id) {
  return request({
    url: '/system/company/getInfo?ids=' + id,
    method: 'post'
  })
}

// 新增党组织信息
export function addOrganization(data) {
  return request({
    url: '/system/company/add',
    method: 'post',
    data: data
  })
}

// 修改党组织信息
export function updateOrganization(data) {
  return request({
    url: '/system/company/update',
    method: 'post',
    data: data
  })
}

// 删除党组织信息
export function delOrganization(id) {
  return request({
    url: '/system/company/remove/' + id,
    method: 'post'
  })
}
