import request from '@/utils/request'

// 查询文明实践列表
export function listCivilization(query) {
  return request({
    url: '/civilization/list',
    method: 'get',
    params: query
  })
}

export function getCivilization(id) {
  return request({
    url: '/civilization/' + id,
    method: 'get'
  })
}

export function addCivilization(data) {
  return request({
    url: '/civilization',
    method: 'post',
    data: data
  })
}

export function updateCivilization(data) {
  return request({
    url: '/civilization',
    method: 'put',
    data: data
  })
}

export function delCivilization(id) {
  return request({
    url: '/civilization/' + id,
    method: 'delete'
  })
}
