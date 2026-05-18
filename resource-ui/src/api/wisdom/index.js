import request from '@/utils/request'

// 查询党员基本信息列表
export function listWisdom(query) {
  return request({
    url: '/system/party/list',
    method: 'get',
    params: query
  })
}

// 查询党员基本信息详细
export function getWisdom(id) {
  return request({
    url: '/system/party/getInfo?ids=' + id,
    method: 'post'
  })
}

// 新增党员基本信息
export function addWisdom(data) {
  return request({
    url: '/system/party/add',
    method: 'post',
    data: data
  })
}

// 修改党员基本信息
export function updateWisdom(data) {
  return request({
    url: '/system/party/update',
    method: 'post',
    data: data
  })
}

// 删除党员基本信息
export function delWisdom(id) {
  return request({
    url: '/system/party/remove?ids=' + id,
    method: 'post'
  })
}
