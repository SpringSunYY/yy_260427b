import request from '@/utils/request'

// 查询民政救济列表
export function listMinzheng(query) {
  return request({
    url: '/village/relief/list',
    method: 'get',
    params: query
  })
}

// 查询民政救济详细
export function getMinzheng(id) {
  return request({
    url: '/village/relief/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增民政救济
export function addMinzheng(data) {
  return request({
    url: '/village/relief/add',
    method: 'post',
    data: data
  })
}

// 修改民政救济
export function updateMinzheng(data) {
  return request({
    url: '/village/relief/update',
    method: 'post',
    data: data
  })
}

// 删除民政救济
export function delMinzheng(id) {
  return request({
    url: '/village/relief/remove?ids=' + id,
    method: 'delete'
  })
}
