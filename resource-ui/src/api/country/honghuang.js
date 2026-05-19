import request from '@/utils/request'

// 查询红黄榜列表
export function listHonghuang(query) {
  return request({
    url: '/village/redAndYellow/list',
    method: 'get',
    params: query
  })
}

export function getHonghuang(id) {
  return request({
    url: '/village/redAndYellow/getInfo?id=' + id,
    method: 'get'
  })
}

export function addHonghuang(data) {
  return request({
    url: '/village/redAndYellow/add',
    method: 'post',
    data: data
  })
}

export function updateHonghuang(data) {
  return request({
    url: '/village/redAndYellow/update',
    method: 'post',
    data: data
  })
}

export function delHonghuang(id) {
  return request({
    url: '/village/redAndYellow/remove?ids=' + id,
    method: 'post'
  })
}
