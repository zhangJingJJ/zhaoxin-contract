import request from '@/utils/request'

// 查询履约任务消息列表
export function listFulfilTaskMessage(query) {
  return request({
    url: '/contract/fulfilTaskMessage/list',
    method: 'get',
    params: query
  })
}

// 新增履约任务消息
export function addFulfilTaskMessage(data) {
  return request({
    url: '/contract/fulfilTaskMessage',
    method: 'post',
    data: data
  })
}

// 修改履约任务消息
export function updateFulfilTaskMessage(data) {
  return request({
    url: '/contract/fulfilTaskMessage',
    method: 'put',
    data: data
  })
}

// 删除履约任务消息
export function delFulfilTaskMessage(id) {
  return request({
    url: '/contract/fulfilTaskMessage/' + id,
    method: 'delete'
  })
}
