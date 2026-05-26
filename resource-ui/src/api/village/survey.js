import request from '@/utils/request'

export function getSurvey() {
  return request({
    url: '/system/survey/list',
    method: 'get'
  })
}

export function updateSurvey(data) {
  return request({
    url: '/system/survey/update',
    method: 'post',
    data: data
  })
}
