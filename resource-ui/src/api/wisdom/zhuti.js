import request from '@/utils/request'

// 查询主题党日列表
export function listZhuti(query) {
  return request({
    url: '/wisdom/zhuti/list',
    method: 'get',
    params: query
  })
}

// 查询主题党日详细
export function getZhuti(id) {
  return request({
    url: '/wisdom/zhuti/' + id,
    method: 'get'
  })
}

// 新增主题党日
export function addZhuti(data) {
  return request({
    url: '/wisdom/zhuti',
    method: 'post',
    data: data
  })
}

// 修改主题党日
export function updateZhuti(data) {
  return request({
    url: '/wisdom/zhuti',
    method: 'put',
    data: data
  })
}

// 删除主题党日
export function delZhuti(id) {
  return request({
    url: '/wisdom/zhuti/' + id,
    method: 'delete'
  })
}
