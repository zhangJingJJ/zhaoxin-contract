import request from '@/utils/request'

// 查询消息提醒计划任务列表
export function listSchedule(query) {
  return request({
    url: '/notify/schedule/list',
    method: 'get',
    params: query
  })
}

// 查询消息提醒计划任务详细
export function getSchedule(ID) {
  return request({
    url: '/notify/schedule/' + ID,
    method: 'get'
  })
}

// 新增消息提醒计划任务
export function addSchedule(data) {
  return request({
    url: '/notify/schedule',
    method: 'post',
    data: data
  })
}

// 修改消息提醒计划任务
export function updateSchedule(data) {
  return request({
    url: '/notify/schedule',
    method: 'put',
    data: data
  })
}

// 删除消息提醒计划任务
export function delSchedule(ID) {
  return request({
    url: '/notify/schedule/' + ID,
    method: 'delete'
  })
}
