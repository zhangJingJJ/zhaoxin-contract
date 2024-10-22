import request from '@/utils/request'

// 查询模板条款库列表
export function listTemplateClause(query) {
  return request({
    url: '/template/templateClause/list',
    method: 'get',
    params: query
  })
}

// 查询模板条款库详细
export function getTemplateClause(id) {
  return request({
    url: '/template/templateClause/' + id,
    method: 'get'
  })
}

// 新增模板条款库
export function addTemplateClause(data) {
  return request({
    url: '/template/templateClause',
    method: 'post',
    data: data
  })
}

// 修改模板条款库
export function updateTemplateClause(data) {
  return request({
    url: '/template/templateClause',
    method: 'put',
    data: data
  })
}

// 删除模板条款库
export function delTemplateClause(id) {
  return request({
    url: '/template/templateClause/' + id,
    method: 'delete'
  })
}
// 新增模板类型
export function addTemplateClauseType(data) {
  return request({
    url: '/template/templateClauseType',
    method: 'post',
    data: data
  })
}

// 条款类型下拉框
export function getAllClauseType() {
  return request({
    url: '/template/templateClauseType/getAllClauseType',
    method: 'get'
  })
}
