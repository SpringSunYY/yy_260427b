import request from '@/utils/request'

// 查询主题党日列表
export function listZhuti(query) {
  return request({
    url: '/system/day/list',
    method: 'get',
    params: query
  })
}

// 查询主题党日详细
export function getZhuti(id) {
  return request({
    url: '/system/day/getInfo?ids=' + id,
    method: 'post'
  })
}

// 新增主题党日
export function addZhuti(data) {
  return request({
    url: '/system/day/add',
    method: 'post',
    data: data
  })
}

// 修改主题党日
export function updateZhuti(data) {
  return request({
    url: '/system/day/update',
    method: 'post',
    data: data
  })
}

// 删除主题党日
export function delZhuti(id) {
  return request({
    url: '/system/day/remove?ids=' + id,
    method: 'post'
  })
}
