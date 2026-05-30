import request from "@/utils/request";

// 查询合同变更单列表
export function listChangeContract(query) {
  return request({
    url: "/contract/changeForm/list",
    method: "get",
    params: query,
  });
}

// 查询合同变更单列表
export function listChangeForm(query) {
  return request({
    url: "/contract/changeForm/changeList",
    method: "get",
    params: query,
  });
}

// 生成变更单号
export function createCode(code, query) {
  return request({
    url: "/conf/billRule/getBillNumber/" + code,
    method: "get",
    params: query,
  });
}

// 查询合同明细
export function getContractInfo(id) {
  return request({
    url: "/contract/changeForm/contract/" + id,
    method: "get",
  });
}

// 通过instanceId查询信息
export function getChangeFormByInstanceId(id) {
return request({
    url: "/contract/changeForm/instance/" + id,
    method: "get",
});
}

// 查询合同变更单详细
export function getChangeForm(id) {
  return request({
    url: "/contract/changeForm/" + id,
    method: "get",
  });
}

// 新增合同变更单
export function addChangeForm(data) {
  return request({
    url: "/contract/changeForm",
    method: "post",
    data: data,
  });
}

// 修改合同变更单
export function updateChangeForm(data) {
  return request({
    url: "/contract/changeForm",
    method: "put",
    data: data,
  });
}

// 删除合同变更单
export function delChangeForm(id) {
  return request({
    url: "/contract/changeForm/" + id,
    method: "delete",
  });
}

// 审批通过
export function auditSuccess(data) {
  return request({
    url: "/contract/changeForm/auditSuccess",
    method: "post",
    data: data,
  });
}

// 审批失败
export function auditFail(data) {
  return request({
    url: "/contract/changeForm/auditFail",
    method: "post",
    data: data,
  });
}

// 审批撤销
export function auditCancel(data) {
  return request({
    url: "/contract/changeForm/auditCancel",
    method: "post",
    data: data,
  });
}

// 查询用章明细
export function getSeal(id) {
  return request({
    url: "/contract/changeForm/getSeal/" + id,
    method: "get",
  });
}

// 提交用印申请
export function applyStamp(data) {
  return request({
    url: "/contract/changeForm/applyStamp",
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

// 上传双章合同
export function uploadSealContract(data) {
  return request({
    url: '/contract/changeForm/uploadSealContract',
    method: 'post',
    data: data
  })
}
