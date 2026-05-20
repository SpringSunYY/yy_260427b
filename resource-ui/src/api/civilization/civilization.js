import request from '@/utils/request'

// 查询文明实践列表
export function listCivilization(query) {
  return request({
    url: '/village/civilization/list',
    method: 'get',
    params: query
  })
}

// 查询文明实践详细
export function getCivilization(id) {
  return request({
    url: '/village/civilization/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增文明实践
export function addCivilization(data) {
  return request({
    url: '/village/civilization/add',
    method: 'post',
    data: data
  })
}

// 修改文明实践
export function updateCivilization(data) {
  return request({
    url: '/village/civilization/update',
    method: 'post',
    data: data
  })
}

// 删除文明实践
export function delCivilization(id) {
  return request({
    url: '/village/civilization/remove?ids=' + id,
    method: 'post'
  })
}
