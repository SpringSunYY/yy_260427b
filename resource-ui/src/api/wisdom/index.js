import request from '@/utils/request'

// 查询党员列表
export function listDangyuan(query) {
  return request({
    url: '/wisdom/index/list',
    method: 'get',
    params: query
  })
}

export function getDangyuan(id) {
  return request({
    url: '/wisdom/index/' + id,
    method: 'get'
  })
}

export function addDangyuan(data) {
  return request({
    url: '/wisdom/index',
    method: 'post',
    data: data
  })
}

export function updateDangyuan(data) {
  return request({
    url: '/wisdom/index',
    method: 'put',
    data: data
  })
}

export function delDangyuan(id) {
  return request({
    url: '/wisdom/index/' + id,
    method: 'delete'
  })
}
