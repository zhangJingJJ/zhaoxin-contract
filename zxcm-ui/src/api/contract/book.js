import request from '@/utils/request'

// 查询合同台账列表
export function listContractBook(query) {
  return request({
    url: '/contract/book/list',
    method: 'get',
    params: query
  })
}
