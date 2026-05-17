import request from '@/utils/request'

export function getSurvey() {
  return request({
    url: '/village/survey',
    headers: {
      isToken: false
    },
    method: 'get'
  })
}

export function updateSurvey(data) {
  return request({
    url: '/village/survey',
    method: 'put',
    data: data
  })
}
