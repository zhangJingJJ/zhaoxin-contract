import request from '@/utils/request'

// 查询合同借阅记录列表
export function listBorrow(query) {
  return request({
    url: '/contract/borrow/list',
    method: 'get',
    params: query
  })
}

// 查询合同借阅记录详细
export function getBorrow(id) {
  return request({
    url: '/contract/borrow/' + id,
    method: 'get'
  })
}

// 新增合同借阅记录
export function addBorrow(data) {
  return request({
    url: '/contract/borrow',
    method: 'post',
    data: data
  })
}

// 修改合同借阅记录
export function updateBorrow(data) {
  return request({
    url: '/contract/borrow',
    method: 'put',
    data: data
  })
}

// 删除合同借阅记录
export function delBorrow(id) {
  return request({
    url: '/contract/borrow/' + id,
    method: 'delete'
  })
}

export function contractList(query) {
  return request({
    url: '/contract/borrow/contractList',
    method: 'get',
    params: query
  })
}

export function myBorrowList(query) {
  return request({
    url: '/contract/borrow/myBorrowList',
    method: 'get',
    params: query
  })
}
export function myHisBorrowList(query) {
  return request({
    url: '/contract/borrow/myHisBorrowList',
    method: 'get',
    params: query
  })
}

// 合同收回
export function preBack(id) {
  return request({
    url: '/contract/borrow/preBack/' + id,
    method: 'get'
  })
}
// 批量合同收回
export function batchBack(ids) {
  return request({
    url: '/contract/borrow/batchBack/' + ids.join(","),
    method: 'get'
  })
}
//
export function allHisBorrowList(query) {
  return request({
    url: '/contract/borrow/allHisBorrowList',
    method: 'get',
    params: query
  })
}
export function allBorrowList(query) {
  return request({
    url: '/contract/borrow/allBorrowList',
    method: 'get',
    params: query
  })
}
export function allApplyList(query) {
  return request({
    url: '/contract/borrow/allApplyList',
    method: 'get',
    params: query
  })
}

// 审批
export function check(data) {
  return request({
    url: '/contract/borrow/check',
    method: 'post',
    data: data
  })
}
