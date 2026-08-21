import request from "@/utils/request";

// 查询合同审批单列表
export function listContractAuditForm(query) {
  return request({
    url: "/contract/contractAuditForm/list",
    method: "get",
    params: query,
  });
}

// 查询合同审批单详细
export function getContractAuditForm(id) {
  return request({
    url: "/contract/contractAuditForm/" + id,
    method: "get",
  });
}

// 新增合同审批单
export function addContractAuditForm(data) {
  return request({
    url: "/contract/contractAuditForm",
    method: "post",
    data: data,
  });
}

// 修改合同审批单
export function updateContractAuditForm(data) {
  return request({
    url: "/contract/contractAuditForm",
    method: "put",
    data: data,
  });
}

// 删除合同审批单
export function delContractAuditForm(id) {
  return request({
    url: "/contract/contractAuditForm/" + id,
    method: "delete",
  });
}
