import request from '@/utils/request'

// 查询红黄榜列表
export function listHonghuang(query) {
  return request({
    url: '/country/honghuang/list',
    method: 'get',
    params: query
  })
}

export function getHonghuang(id) {
  return request({
    url: '/country/honghuang/' + id,
    method: 'get'
  })
}

export function addHonghuang(data) {
  return request({
    url: '/country/honghuang',
    method: 'post',
    data: data
  })
}

export function updateHonghuang(data) {
  return request({
    url: '/country/honghuang',
    method: 'put',
    data: data
  })
}

export function delHonghuang(id) {
  return request({
    url: '/country/honghuang/' + id,
    method: 'delete'
  })
}
