import request from '@/utils/request'

// 查询消息通知列表
export function listTemplate(query) {
  return request({
    url: '/notify/template/list',
    method: 'get',
    params: query
  })
}

// 查询消息通知详细
export function getTemplate(id) {
  return request({
    url: '/notify/template/' + id,
    method: 'get'
  })
}

// 新增消息通知
export function addTemplate(data) {
  return request({
    url: '/notify/template',
    method: 'post',
    data: data
  })
}

// 修改消息通知
export function updateTemplate(data) {
  return request({
    url: '/notify/template',
    method: 'put',
    data: data
  })
}

// 删除消息通知
export function delTemplate(id) {
  return request({
    url: '/notify/template/' + id,
    method: 'delete'
  })
}
