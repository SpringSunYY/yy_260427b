import request from '@/utils/request'

// 查询工作内容列表
export function listGongzuo(query) {
  return request({
    url: '/village/work/list',
    method: 'get',
    params: query
  })
}

export function getGongzuo(id) {
  return request({
    url: '/village/work/getInfo?id=' + id,
    method: 'get'
  })
}

export function addGongzuo(data) {
  return request({
    url: '/village/work/add',
    method: 'post',
    data: data
  })
}

export function updateGongzuo(data) {
  return request({
    url: '/village/work/update',
    method: 'post',
    data: data
  })
}

export function delGongzuo(id) {
  return request({
    url: '/village/work/remove?ids=' + id,
    method: 'post'
  })
}
