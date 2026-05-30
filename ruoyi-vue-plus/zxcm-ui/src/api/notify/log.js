import request from '@/utils/request'

// 查询消息通知记录列表
export function listLog(query) {
  return request({
    url: '/notify/log/list',
    method: 'get',
    params: query
  })
}

// 查询消息通知记录详细
export function getLog(id) {
  return request({
    url: '/notify/log/' + id,
    method: 'get'
  })
}

// 新增消息通知记录
export function addLog(data) {
  return request({
    url: '/notify/log',
    method: 'post',
    data: data
  })
}

// 修改消息通知记录
export function updateLog(data) {
  return request({
    url: '/notify/log',
    method: 'put',
    data: data
  })
}

// 删除消息通知记录
export function delLog(id) {
  return request({
    url: '/notify/log/' + id,
    method: 'delete'
  })
}
