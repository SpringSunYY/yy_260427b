import request from '@/utils/request'

// 查询数据维护列表
export function listWeihu(query) {
  return request({
    url: '/management/weihu/list',
    method: 'get',
    params: query
  })
}

export function getWeihu(id) {
  return request({
    url: '/management/weihu/' + id,
    method: 'get'
  })
}

export function addWeihu(data) {
  return request({
    url: '/management/weihu',
    method: 'post',
    data: data
  })
}

export function updateWeihu(data) {
  return request({
    url: '/management/weihu',
    method: 'put',
    data: data
  })
}

export function delWeihu(id) {
  return request({
    url: '/management/weihu/' + id,
    method: 'delete'
  })
}
