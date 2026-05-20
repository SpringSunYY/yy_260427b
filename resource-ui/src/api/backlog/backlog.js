import request from '@/utils/request'

// 查询代办事项列表
export function listBacklog(query) {
  return request({
    url: '/village/backlog/list',
    method: 'get',
    params: query
  })
}

// 查询代办事项详细
export function getBacklog(id) {
  return request({
    url: '/village/backlog/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增代办事项
export function addBacklog(data) {
  return request({
    url: '/village/backlog/add',
    method: 'post',
    data: data
  })
}

// 修改代办事项
export function updateBacklog(data) {
  return request({
    url: '/village/backlog/update',
    method: 'post',
    data: data
  })
}

// 删除代办事项
export function delBacklog(id) {
  return request({
    url: '/village/backlog/remove?ids=' + id,
    method: 'post'
  })
}
