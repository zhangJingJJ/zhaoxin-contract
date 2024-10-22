import request from '@/utils/request'

// 查询合同印章列表
export function listSeal(query) {
  return request({
    url: '/conf/seal/list',
    method: 'get',
    params: query
  })
}

// 查询合同印章详细
export function getSeal(id) {
  return request({
    url: '/conf/seal/' + id,
    method: 'get'
  })
}

// 新增合同印章
export function addSeal(data) {
  return request({
    url: '/conf/seal',
    method: 'post',
    data: data
  })
}

// 修改合同印章
export function updateSeal(data) {
  return request({
    url: '/conf/seal',
    method: 'put',
    data: data
  })
}

// 删除合同印章
export function delSeal(id) {
  return request({
    url: '/conf/seal/' + id,
    method: 'delete'
  })
}

// 查询签约主体列表
export function listSigningSubject() {
  return request({
    url: '/conf/signingSubject/showList/select',
    method: 'get'
  })
}

// 查询部门下人拉树结构
export function deptTreeSelect() {
  return request({
    url: '/conf/treeSelect/userSelect',
    method: 'get'
  })
}

// 可用状态修改
export function changeStatus(id, sealStatus) {
  const data = {
    id,
    sealStatus
  }
  return request({
    url: '/conf/seal/changeStatus',
    method: 'put',
    data: data
  })
}
