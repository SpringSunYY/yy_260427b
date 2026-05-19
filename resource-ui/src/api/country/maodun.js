import request from '@/utils/request'

// 查询矛盾调解列表
export function listMaodun(query) {
  return request({
    url: '/village/contradiction/list',
    method: 'get',
    params: query
  })
}

// 查询矛盾调解详细
export function getMaodun(id) {
  return request({
    url: '/village/contradiction/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增矛盾调解
export function addMaodun(data) {
  return request({
    url: '/village/contradiction/add',
    method: 'post',
    data: data
  })
}

// 修改矛盾调解
export function updateMaodun(data) {
  return request({
    url: '/village/contradiction/update',
    method: 'post',
    data: data
  })
}

// 删除矛盾调解
export function delMaodun(id) {
  return request({
    url: '/village/contradiction/remove?ids=' + id,
    method: 'post'
  })
}
