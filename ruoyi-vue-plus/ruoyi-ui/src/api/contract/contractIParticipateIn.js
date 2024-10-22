import request from '@/utils/request'

// 查询合同草拟列表
export function listContract(query) {
    return request({
      url: "/contract/participate/coordinationList",
      method: "get",
      params: query,
    });
  }

// 查询合同用印记录列表
export function listSaelNotes(query) {
  return request({
    url: '/contract/participate/sealList',
    method: 'get',
    params: query
  })
}

// 查询合同复核列表
export function listReview(query) {
  return request({
    url: '/contract/participate/reviewList',
    method: 'get',
    params: query
  })
}