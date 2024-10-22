import request from '@/utils/request'

export function eventList() {
  return request({
    url: '/contract/pointLog/eventList',
    method: 'get',
  })
}

// 查询合同节点日志列表
export function listPointLog(query) {
  return request({
    url: '/contract/pointLog/list',
    method: 'get',
    params: query
  })
}

// 查询合同节点日志详细
export function getPointLog(id) {
  return request({
    url: '/contract/pointLog/' + id,
    method: 'get'
  })
}

// 新增合同节点日志
export function addPointLog(data) {
  return request({
    url: '/contract/pointLog',
    method: 'post',
    data: data
  })
}

// 修改合同节点日志
export function updatePointLog(data) {
  return request({
    url: '/contract/pointLog',
    method: 'put',
    data: data
  })
}

// 删除合同节点日志
export function delPointLog(id) {
  return request({
    url: '/contract/pointLog/' + id,
    method: 'delete'
  })
}
