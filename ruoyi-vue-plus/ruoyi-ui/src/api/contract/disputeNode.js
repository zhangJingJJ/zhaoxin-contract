import request from '@/utils/request'

// 查询纠纷节点登记列表
export function listDisputeNode(query) {
  return request({
    url: '/contract/disputeNode/list',
    method: 'get',
    params: query
  })
}

// 查询纠纷节点登记详细
export function getDisputeNode(id) {
  return request({
    url: '/contract/disputeNode/' + id,
    method: 'get'
  })
}

// 新增纠纷节点登记
export function addDisputeNode(data) {
  return request({
    url: '/contract/disputeNode',
    method: 'post',
    data: data
  })
}

// 修改纠纷节点登记
export function updateDisputeNode(data) {
  return request({
    url: '/contract/disputeNode',
    method: 'put',
    data: data
  })
}

// 删除纠纷节点登记
export function delDisputeNode(id) {
  return request({
    url: '/contract/disputeNode/' + id,
    method: 'delete'
  })
}

export function addContractDispute(data) {
  return request({
    url: '/contract/disputeNode/addContractDispute',
    method: 'post',
    data: data
  })
}

export function delContractDispute(id) {
  return request({
    url: '/contract/disputeNode/deleteContractDispute/' + id,
    method: 'delete'
  })
}

export function contractList(query) {
  return request({
    url: '/contract/disputeNode/contractList',
    method: 'get',
    params: query
  })
}

export function getContract(id) {
  return request({
    url: '/contract/disputeNode/getContract/' + id,
    method: 'get'
  })
}


