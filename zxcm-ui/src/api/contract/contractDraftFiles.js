import request from '@/utils/request'

// 查询合同文件列表
export function listContractDraftFiles(query) {
  return request({
    url: '/contract/contractDraftFiles/list',
    method: 'get',
    params: query
  })
}

// 查询合同文件详细
export function getContractDraftFiles(id) {
  return request({
    url: '/contract/contractDraftFiles/' + id,
    method: 'get'
  })
}

// 新增合同文件
export function addContractDraftFiles(data) {
  return request({
    url: '/contract/contractDraftFiles',
    method: 'post',
    data: data
  })
}

// 修改合同文件
export function updateContractDraftFiles(data) {
  return request({
    url: '/contract/contractDraftFiles',
    method: 'put',
    data: data
  })
}

// 删除合同文件
export function delContractDraftFiles(id) {
  return request({
    url: '/contract/contractDraftFiles/' + id,
    method: 'delete'
  })
}
