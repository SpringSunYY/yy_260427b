import request from '@/utils/request'

// 查询人员信息列表
export function listRenyuan(query) {
  return request({
    url: '/village/people/list',
    method: 'get',
    params: query
  })
}

// 查询人员信息详细
export function getRenyuan(id) {
  return request({
    url: '/village/people/getInfo?id=' + id,
    method: 'get'
  })
}

// 新增人员信息
export function addRenyuan(data) {
  return request({
    url: '/village/people/add',
    method: 'post',
    data: data
  })
}

// 修改人员信息
export function updateRenyuan(data) {
  return request({
    url: '/village/people/update',
    method: 'post',
    data: data
  })
}

// 删除人员信息
export function delRenyuan(id) {
  return request({
    url: '/village/people/remove?ids=' + id,
    method: 'post'
  })
}
