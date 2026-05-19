import request from '@/utils/request'

// 查询园林绿化列表
export function listYuanlin(query) {
  return request({
    url: '/village/landscaping/list',
    method: 'get',
    params: query
  })
}

export function getYuanlin(id) {
  return request({
    url: '/village/landscaping/getInfo?id=' + id,
    method: 'get'
  })
}

export function addYuanlin(data) {
  return request({
    url: '/village/landscaping/add',
    method: 'post',
    data: data
  })
}

export function updateYuanlin(data) {
  return request({
    url: '/village/landscaping/update',
    method: 'post',
    data: data
  })
}

export function delYuanlin(id) {
  return request({
    url: '/village/landscaping/remove?ids=' + id,
    method: 'post'
  })
}
