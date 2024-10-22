import request from '@/utils/request'

// 查询模板合同要素列表
export function listTemplateElement(query) {
  return request({
    url: '/template/templateElement/list',
    method: 'get',
    params: query
  })
}

// 查询模板合同要素详细
export function getTemplateElement(id) {
  return request({
    url: '/template/templateElement/' + id,
    method: 'get'
  })
}

// 新增模板合同要素
export function addTemplateElement(data) {
  return request({
    url: '/template/templateElement',
    method: 'post',
    data: data
  })
}

// 修改模板合同要素
export function updateTemplateElement(data) {
  return request({
    url: '/template/templateElement',
    method: 'put',
    data: data
  })
}

// 删除模板合同要素
export function delTemplateElement(id) {
  return request({
    url: '/template/templateElement/' + id,
    method: 'delete'
  })
}
// 查询模板合同要素详细
export function getAllInputType() {
  return request({
    url: '/system/field/getAllInputType',
    method: 'get'
  })
}

