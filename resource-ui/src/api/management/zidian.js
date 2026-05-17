import request from '@/utils/request'

// 查询数据字典列表
export function listZidian(query) {
  return request({
    url: '/management/zidian/list',
    method: 'get',
    params: query
  })
}

export function getZidian(id) {
  return request({
    url: '/management/zidian/' + id,
    method: 'get'
  })
}

export function addZidian(data) {
  return request({
    url: '/management/zidian',
    method: 'post',
    data: data
  })
}

export function updateZidian(data) {
  return request({
    url: '/management/zidian',
    method: 'put',
    data: data
  })
}

export function delZidian(id) {
  return request({
    url: '/management/zidian/' + id,
    method: 'delete'
  })
}
