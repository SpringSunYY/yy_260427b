import request from '@/utils/request'

// 查询移风易俗列表
export function listYifeng(query) {
  return request({
    url: '/country/yifeng/list',
    method: 'get',
    params: query
  })
}

export function getYifeng(id) {
  return request({
    url: '/country/yifeng/' + id,
    method: 'get'
  })
}

export function addYifeng(data) {
  return request({
    url: '/country/yifeng',
    method: 'post',
    data: data
  })
}

export function updateYifeng(data) {
  return request({
    url: '/country/yifeng',
    method: 'put',
    data: data
  })
}

export function delYifeng(id) {
  return request({
    url: '/country/yifeng/' + id,
    method: 'delete'
  })
}
