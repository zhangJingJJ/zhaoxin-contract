import request from '@/utils/request'

// 查询资质信息列表
export function listQualification(query) {
  return request({
    url: '/conf/qualification/list',
    method: 'get',
    params: query
  })
}

// 查询资质信息详细
export function getQualification(id) {
  return request({
    url: '/conf/qualification/' + id,
    method: 'get'
  })
}

// 新增资质信息
export function addQualification(data) {
  return request({
    url: '/conf/qualification',
    method: 'post',
    data: data
  })
}

// 修改资质信息
export function updateQualification(data) {
  return request({
    url: '/conf/qualification',
    method: 'put',
    data: data
  })
}

// 删除资质信息
export function delQualification(id) {
  return request({
    url: '/conf/qualification/' + id,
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

// 查询签约主体列表
export function listSigningSubject() {
  return request({
    url: '/conf/signingSubject/showList/select',
    method: 'get'
  })
}
