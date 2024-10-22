import request from '@/utils/request'

// 查询待我协同的合同
export function listDraftCoordination(query) {
  return request({
    url: '/contract/coordination/myContractInfo',
    method: 'get',
    params: query
  })
}