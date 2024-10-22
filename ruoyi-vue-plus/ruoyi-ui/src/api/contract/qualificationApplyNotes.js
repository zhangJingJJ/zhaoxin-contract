import request from '@/utils/request'

// 查询资质申请记录列表
export function listQualificationApply(query) {
  return request({
    url: '/contract/qualificationApplyNotes/list',
    method: 'get',
    params: query
  })
}

// 查询资质申请记录详细
export function getQualificationApply(id) {
  return request({
    url: '/contract/qualificationApply/' + id,
    method: 'get'
  })
}

// 新增资质申请记录
export function addQualificationApply(data) {
  return request({
    url: '/contract/qualificationApply',
    method: 'post',
    data: data
  })
}

// 修改资质申请记录
export function updateQualificationApply(data) {
  return request({
    url: '/contract/qualificationApply',
    method: 'put',
    data: data
  })
}

// 删除资质申请记录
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
