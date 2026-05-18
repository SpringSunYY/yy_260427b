import request from '@/utils/request'

// 查询特色活动列表
export function listTese(query) {
  return request({
    url: '/system/activity/list',
    method: 'get',
    params: query
  })
}

// 查询特色活动详细
export function getTese(id) {
  return request({
    url: '/system/activity/getInfo?ids=' + id,
    method: 'post'
  })
}

// 新增特色活动
export function addTese(data) {
  return request({
    url: '/system/activity/add',
    method: 'post',
    data: data
  })
}

// 修改特色活动
export function updateTese(data) {
  return request({
    url: '/system/activity/update',
    method: 'post',
    data: data
  })
}

// 删除特色活动
export function delTese(id) {
  return request({
    url: '/system/activity/remove?ids=' + id,
    method: 'post'
  })
}
