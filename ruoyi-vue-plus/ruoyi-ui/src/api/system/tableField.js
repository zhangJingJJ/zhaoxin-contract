import request from '@/utils/request'

// 查询子表管理列表
export function listTableField(query) {
  return request({
    url: '/system/tableField/list',
    method: 'get',
    params: query
  })
}

// 查询子表管理详细
export function getTableField(id) {
  return request({
    url: '/system/tableField/' + id,
    method: 'get'
  })
}

// 新增子表管理
export function addTableField(data) {
  return request({
    url: '/system/tableField',
    method: 'post',
    data: data
  })
}

// 修改子表管理
export function updateTableField(data) {
  return request({
    url: '/system/tableField',
    method: 'put',
    data: data
  })
}

// 删除子表管理
export function delTableField(id) {
  return request({
    url: '/system/tableField/' + id,
    method: 'delete'
  })
}
