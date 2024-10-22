import request from '@/utils/request'

// 查询停车场列表
export function listSimple(query) {
  return request({
    url: '/conf/simple/list',
    method: 'get',
    params: query
  })
}

// 查询停车场详细
export function getSimple(id) {
  return request({
    url: '/conf/simple/' + id,
    method: 'get'
  })
}

// 新增停车场
export function addSimple(data) {
  return request({
    url: '/conf/simple',
    method: 'post',
    data: data
  })
}

// 修改停车场
export function updateSimple(data) {
  return request({
    url: '/conf/simple',
    method: 'put',
    data: data
  })
}

// 删除停车场
export function delSimple(id) {
  return request({
    url: '/conf/simple/' + id,
    method: 'delete'
  })
}
