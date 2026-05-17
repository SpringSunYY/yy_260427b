import request from '@/utils/request'

// 查询三会一课列表
export function listSanhui(query) {
  return request({
    url: '/wisdom/sanhui/list',
    method: 'get',
    params: query
  })
}

// 查询三会一课详细
export function getSanhui(id) {
  return request({
    url: '/wisdom/sanhui/' + id,
    method: 'get'
  })
}

// 新增三会一课
export function addSanhui(data) {
  return request({
    url: '/wisdom/sanhui',
    method: 'post',
    data: data
  })
}

// 修改三会一课
export function updateSanhui(data) {
  return request({
    url: '/wisdom/sanhui',
    method: 'put',
    data: data
  })
}

// 删除三会一课
export function delSanhui(id) {
  return request({
    url: '/wisdom/sanhui/' + id,
    method: 'delete'
  })
}
