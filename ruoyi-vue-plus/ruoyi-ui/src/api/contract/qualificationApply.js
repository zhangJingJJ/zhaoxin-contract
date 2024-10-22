import request from '@/utils/request'

// 查询我的资质申请
export function myListQualificationApply(query) {
  return request({
    url: '/contract/qualificationApply/myList',
    method: 'get',
    params: query
  })
}

// 查询我的资质申请历史
export function historyListQualificationApply(query) {
  return request({
    url: '/contract/qualificationApply/historyList',
    method: 'get',
    params: query
  })
}

// 查询资质申请列表
export function listQualificationApply(query) {
  return request({
    url: '/contract/qualificationApply/list',
    method: 'get',
    params: query
  })
}

// 在借中的资质申请列表
export function borrowingList(query) {
  return request({
    url: '/contract/qualificationApply/borrowingList',
    method: 'get',
    params: query
  })
}

listQualificationApply

// 查询资质申请详细
export function getQualificationApply(id) {
  return request({
    url: '/contract/qualificationApply/' + id,
    method: 'get'
  })
}

// 新增资质申请
export function addQualificationApply(data) {
  return request({
    url: '/contract/qualificationApply',
    method: 'post',
    data: data
  })
}
// 资质代申请
export function proxyAddQualificationApply(data) {
  return request({
    url: '/contract/qualificationApply/proxyAdd',
    method: 'post',
    data: data
  })
}

// 修改资质申请
export function updateQualificationApply(data) {
  return request({
    url: '/contract/qualificationApply',
    method: 'put',
    data: data
  })
}

// 删除资质申请
export function delQualificationApply(id) {
  return request({
    url: '/contract/qualificationApply/' + id,
    method: 'delete'
  })
}

// 查询部门下人拉树结构
export function deptTreeSelect() {
  return request({
    url: "/conf/treeSelect/userSelect",
    method: "get",
  });
}

// 审批
export function applySign(data) {
  return request({
    url: '/contract/qualificationApply/applySign',
    method: 'post',
    data: data
  });
}

// 查询资质文件
export function getTemplateDraftsDetail(id) {
  return request({
      url: '/contract/qualificationApply/details/' + id,
      method: 'get'
  })
}

// 收回资质借阅
export function preBack(id) {
  return request({
    url: '/contract/qualificationApply/preBack/' + id,
    method: 'get'
  })
}
