import request from '@/utils/request'

// 查询三会一课列表
export function listSanhui(query) {
  return request({
    url: '/system/meeting/list',
    method: 'get',
    params: query
  })
}

// 查询三会一课详细
export function getSanhui(id) {
  return request({
    url: '/system/meeting/getInfo?ids=' + id,
    method: 'post'
  })
}

// 新增三会一课
export function addSanhui(data) {
  return request({
    url: '/system/meeting/add',
    method: 'post',
    data: data
  })
}

// 修改三会一课
export function updateSanhui(data) {
  return request({
    url: '/system/meeting/update',
    method: 'post',
    data: data
  })
}

// 删除三会一课
export function delSanhui(id) {
  return request({
    url: '/system/meeting/remove?ids=' + id,
    method: 'post'
  })
}
