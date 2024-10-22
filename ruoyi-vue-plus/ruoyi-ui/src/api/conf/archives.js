import request from '@/utils/request'

// 查询档案管理列表
export function listArchives(query) {
  return request({
    url: '/conf/archives/list',
    method: 'get',
    params: query
  })
}

// 查询档案管理列表,不分页
export function listAllArchives(query) {
  return request({
    url: '/conf/archives/allList',
    method: 'get',
    params: query
  })
}

// 查询档案管理详细
export function getArchives(id) {
  return request({
    url: '/conf/archives/' + id,
    method: 'get'
  })
}

// 新增档案管理
export function addArchives(data) {
  return request({
    url: '/conf/archives',
    method: 'post',
    data: data
  })
}

// 修改档案管理
export function updateArchives(data) {
  return request({
    url: '/conf/archives',
    method: 'put',
    data: data
  })
}

// 删除档案管理
export function delArchives(id) {
  return request({
    url: '/conf/archives/' + id,
    method: 'delete'
  })
}

// 生成档案编号
export function createCode(code,query) {
  return request({
    url: '/conf/billRule/getBillNumber/' + code,
    method: 'get',
    params: query
  })
}

// 删除编码缓存
export function useBillCode(code) {
  return request({
    url: "/conf/billRule/useBillNumber/" + code,
    method: "get"
  });
}
