import request from '@/utils/request'

// 查询工作内容列表
export function listGongzuo(query) {
  return request({
    url: '/country/gongzuo/list',
    method: 'get',
    params: query
  })
}

export function getGongzuo(id) {
  return request({
    url: '/country/gongzuo/' + id,
    method: 'get'
  })
}

export function addGongzuo(data) {
  return request({
    url: '/country/gongzuo',
    method: 'post',
    data: data
  })
}

export function updateGongzuo(data) {
  return request({
    url: '/country/gongzuo',
    method: 'put',
    data: data
  })
}

export function delGongzuo(id) {
  return request({
    url: '/country/gongzuo/' + id,
    method: 'delete'
  })
}
