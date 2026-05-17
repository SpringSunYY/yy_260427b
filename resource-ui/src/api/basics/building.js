import request from '@/utils/request'

// 查询楼房列表
export function listBuilding(query) {
  return request({
    url: '/village/building/list',
    method: 'get',
    params: query
  })
}

// 查询楼房详细
export function getBuilding(id) {
  return request({
    url: '/village/building/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增楼房
export function addBuilding(data) {
  return request({
    url: '/village/building/add',
    method: 'post',
    data: data
  })
}

// 修改楼房
export function updateBuilding(data) {
  return request({
    url: '/village/building/update',
    method: 'post',
    data: data
  })
}

// 删除楼房
export function delBuilding(id) {
  return request({
    url: '/village/building/remove?ids=' + id,
    method: 'post'
  })
}
