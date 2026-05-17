import request from '@/utils/request'

// 查询党员列表
export function listDangyuan(query) {
  return request({
    url: '/wisdom/dangyuan/list',
    method: 'get',
    params: query
  })
}

// 查询党员详细
export function getDangyuan(id) {
  return request({
    url: '/wisdom/dangyuan/' + id,
    method: 'get'
  })
}

// 新增党员
export function addDangyuan(data) {
  return request({
    url: '/wisdom/dangyuan',
    method: 'post',
    data: data
  })
}

// 修改党员
export function updateDangyuan(data) {
  return request({
    url: '/wisdom/dangyuan',
    method: 'put',
    data: data
  })
}

// 删除党员
export function delDangyuan(id) {
  return request({
    url: '/wisdom/dangyuan/' + id,
    method: 'delete'
  })
}
