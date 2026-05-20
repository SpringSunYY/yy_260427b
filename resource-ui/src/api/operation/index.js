import request from '@/utils/request'

// 查询运营管理列表
export function listOperation(query) {
  return request({
    url: '/system/operate/list',
    method: 'get',
    params: query
  })
}

export function getOperation(id) {
  return request({
    url: '/system/operate/' + id,
    method: 'get'
  })
}

export function addOperation(data) {
  return request({
    url: '/system/operate',
    method: 'post',
    data: data
  })
}

export function updateOperation(data) {
  return request({
    url: '/system/operate/update',
    method: 'post',
    data: data
  })
}

export function delOperation(id) {
  return request({
    url: '/system/operate/' + id,
    method: 'delete'
  })
}

// 配置刷新频率
export function list(query) {
  return request({
    url: '/village/configRefresh/list',
    method: 'get',
    params: query
  })
}

export function update(data) {
  return request({
    url: '/village/configRefresh/update',
    method: 'post',
    data: data
  })
}
