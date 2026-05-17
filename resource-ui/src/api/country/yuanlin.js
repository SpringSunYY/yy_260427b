import request from '@/utils/request'

// 查询园林绿化列表
export function listYuanlin(query) {
  return request({
    url: '/country/yuanlin/list',
    method: 'get',
    params: query
  })
}

export function getYuanlin(id) {
  return request({
    url: '/country/yuanlin/' + id,
    method: 'get'
  })
}

export function addYuanlin(data) {
  return request({
    url: '/country/yuanlin',
    method: 'post',
    data: data
  })
}

export function updateYuanlin(data) {
  return request({
    url: '/country/yuanlin',
    method: 'put',
    data: data
  })
}

export function delYuanlin(id) {
  return request({
    url: '/country/yuanlin/' + id,
    method: 'delete'
  })
}
