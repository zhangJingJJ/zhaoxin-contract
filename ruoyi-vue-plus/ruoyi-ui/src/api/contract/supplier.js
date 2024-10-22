import request from '@/utils/request'
// 查询合作方供应商评估列表
export function putEvaluate(data) {
  return request({
    url: '/counterpart/evaluate',
    method: 'put',
    data
  })
}

// 查询合作方供应商评估列表
export function getEvaluate(query) {
  return request({
    url: '/counterpart/evaluate',
    method: 'get',
    params: query
  })
}
