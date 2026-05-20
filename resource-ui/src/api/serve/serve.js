import request from '@/utils/request'

// 查询便民服务列表
export function listServe(query) {
  return request({
    url: '/village/serve/list',
    method: 'get',
    params: query
  })
}

// 查询便民服务详细
export function getServe(id) {
  return request({
    url: '/village/serve/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增便民服务
export function addServe(data) {
  return request({
    url: '/village/serve/add',
    method: 'post',
    data: data
  })
}

// 修改便民服务
export function updateServe(data) {
  return request({
    url: '/village/serve/update',
    method: 'post',
    data: data
  })
}

// 删除便民服务
export function delServe(id) {
  return request({
    url: '/village/serve/remove?ids=' + id,
    method: 'post'
  })
}
