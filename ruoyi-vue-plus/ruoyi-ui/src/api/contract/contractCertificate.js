import request from '@/utils/request'

// 查询用印管理列表
export function listSeal(query) {
  return request({
    url: '/contract/certificate/list',
    method: 'get',
    params: query
  })
}

// 查询用印管理列表
export function changeList(query) {
  return request({
    url: '/contract/seal/changeList',
    method: 'get',
    params: query
  })
}

// 查询用印管理详细
export function getSeal(id) {
  return request({
    url: '/contract/seal/' + id,
    method: 'get'
  })
}

// 新增用印管理
export function addSeal(data) {
  return request({
    url: '/contract/seal',
    method: 'post',
    data: data
  })
}

// 修改用印管理
export function updateSeal(data) {
  return request({
    url: '/contract/seal',
    method: 'put',
    data: data
  })
}

// 删除用印管理
export function delSeal(id) {
  return request({
    url: '/contract/seal/' + id,
    method: 'delete'
  })
}

// 查询用章明细
export function getSealDetailed(id) {
  return request({
    url: "/contract/certificate/getCertificate/" + id,
    method: "get",
  });
}

// 确认签署
export function applyStampPass(data) {
  return request({
    url: "/contract/certificate/certificateRegisterPass",
    method: "post",
    data: data,
  });
}

// 拒绝签署
export function applyStampRefuse(data) {
  return request({
    url: "/contract/certificate/certificateRegisterRefuse",
    method: "post",
    data: data,
  });
}
