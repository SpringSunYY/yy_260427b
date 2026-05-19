import request from '@/utils/request'

// 查询移风易俗列表
export function listYifeng(query) {
  return request({
    url: '/village/transformSocial/list',
    method: 'get',
    params: query
  })
}

export function getYifeng(id) {
  return request({
    url: '/village/transformSocial/getInfo?id=' + id,
    method: 'get'
  })
}

export function addYifeng(data) {
  return request({
    url: '/village/transformSocial/add',
    method: 'post',
    data: data
  })
}

export function updateYifeng(data) {
  return request({
    url: '/village/transformSocial/update',
    method: 'post',
    data: data
  })
}

export function delYifeng(id) {
  return request({
    url: '/village/transformSocial/remove?ids=' + id,
    method: 'post'
  })
}
