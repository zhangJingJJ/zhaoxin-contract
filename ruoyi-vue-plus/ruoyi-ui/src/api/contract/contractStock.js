import request from "@/utils/request";

// 查询合同草拟列表
export function listContractStock(query) {
  return request({
    url: "/contract/contractStock/list",
    method: "get",
    params: query,
  });
}


// 作废
export function addCancelRemark(data) {
  return request({
    url: "/contract/contractStock/cancelContract",
    method: "post",
    data: data,
  });
}
