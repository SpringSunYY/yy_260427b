import request from '@/utils/request'

// 查询计划生育列表
export function listJihua(query) {
  return request({
    url: '/village/family/list',
    method: 'get',
    params: query
  })
}

// 查询计划生育详细
export function getJihua(id) {
  return request({
    url: '/village/family/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增计划生育
export function addJihua(data) {
  return request({
    url: '/village/family/add',
    method: 'post',
    data: data
  })
}

// 修改计划生育
export function updateJihua(data) {
  return request({
    url: '/village/family/update',
    method: 'post',
    data: data
  })
}

// 删除计划生育
export function delJihua(id) {
  return request({
    url: '/village/family/remove?ids=' + id,
    method: 'delete'
  })
}
