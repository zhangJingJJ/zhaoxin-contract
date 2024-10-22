import request from '@/utils/request'

// 查询模板条款类型列表
export function listTemplateClauseType(query) {
  return request({
    url: '/template/templateClauseType/list',
    method: 'get',
    params: query
  })
}

// 查询模板条款类型详细
export function getTemplateClauseType(id) {
  return request({
    url: '/template/templateClauseType/' + id,
    method: 'get'
  })
}

// 新增模板条款类型
export function addTemplateClauseType(data) {
  return request({
    url: '/template/templateClauseType',
    method: 'post',
    data: data
  })
}

// 修改模板条款类型
export function updateTemplateClauseType(data) {
  return request({
    url: '/template/templateClauseType',
    method: 'put',
    data: data
  })
}

// 删除模板条款类型
export function delTemplateClauseType(id) {
  return request({
    url: '/template/templateClauseType/' + id,
    method: 'delete'
  })
}
