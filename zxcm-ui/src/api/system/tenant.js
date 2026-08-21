import request from '@/utils/request'

// 查询租户管理列表
export function listTenant(query) {
  return request({
    url: '/system/tenant/list',
    method: 'get',
    params: query
  })
}

// 根据租户id 查询模块
export function getBusinessModuleByTenantId(id) {
  return request({
    url: '/system/tenant/businessModuleByTenantId/' + id,
    method: 'get'
  })
}

// 新增租户购买菜单管理
export function addBuyModule(data) {
  return request({
    url: '/system/tenant/buyModule',
    method: 'post',
    data: data
  })
}

// 查询租户管理详细
export function getTenant(id) {
  return request({
    url: '/system/tenant/' + id,
    method: 'get'
  })
}

// 新增租户管理
export function addTenant(data) {
  return request({
    url: '/system/tenant',
    method: 'post',
    data: data
  })
}

// 修改租户管理
export function updateTenant(data) {
  return request({
    url: '/system/tenant',
    method: 'put',
    data: data
  })
}

// 删除租户管理
export function delTenant(id) {
  return request({
    url: '/system/tenant/' + id,
    method: 'delete'
  })
}
