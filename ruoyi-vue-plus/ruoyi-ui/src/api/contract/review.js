import request from '@/utils/request'

// 查询合同复核列表
export function listAll(query) {
    return request({
      url: '/contract/review/all',
      method: 'get',
      params: query
    })
  }

// 查询合同复核列表
export function listReview(query) {
  return request({
    url: '/contract/review/list',
    method: 'get',
    params: query
  })
}

// 查询合同复核列表
export function lisChangeReview(query) {
  return request({
    url: '/contract/review/changeList',
    method: 'get',
    params: query
  })
}

// 查询合同复核详细
export function getReview(id) {
  return request({
    url: '/contract/review/' + id,
    method: 'get'
  })
}

// 新增合同复核
export function addReview(data) {
  return request({
    url: '/contract/review',
    method: 'post',
    data: data
  })
}

// 修改合同复核
export function updateReview(data) {
  return request({
    url: '/contract/review',
    method: 'put',
    data: data
  })
}

// 删除合同复核
export function delReview(id) {
  return request({
    url: '/contract/review/' + id,
    method: 'delete'
  })
}

// 复核通过
export function applyReviewPass(data) {
  return request({
    url: "/contract/review/reviewPass",
    method: "post",
    data: data,
  });
}

// 复核不通过
export function applyReviewRefuse(data) {
  return request({
    url: "/contract/review/reviewRefuse",
    method: "post",
    data: data,
  });
}

// 查询部门下人拉树结构
export function deptTreeSelect() {
  return request({
    url: '/conf/treeSelect/userSelect',
    method: 'get'
  })
}

// 变更合同负责人
export function contractCharge(data) {
  return request({
    url: "/contract/review/contractCharge",
    method: "post",
    data: data,
  });
}

// 变更复核通过
export function applyChangeReviewPass(data) {
  return request({
    url: "/contract/changeForm/reviewPass",
    method: "post",
    data: data,
  });
}

// 变更复核不通过
export function applyChangeReviewRefuse(data) {
  return request({
    url: "/contract/changeForm/reviewRefuse",
    method: "post",
    data: data,
  });
}

