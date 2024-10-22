import request from "@/utils/request";

// 合同任务管理的列表
export function myContractTaskList(query) {
  return request({
    url: "/contract/myContractTask/myContractList",
    method: "get",
    params: query,
  });
}

// 即将到期的合同列表
export function contractRemindList(query) {
  return request({
    url: "/contract/myContractTask/contractRemid",
    method: "get",
    params: query,
  });
}

// 关闭合同
export function closeContract(data) {
  return request({
    url: "/contract/myContractTask/closeContract",
    method: "get",
    params: data,
  });
}

// 续约设置
export function applySign(data) {
  return request({
    url: "/contract/myContractTask/applySign",
    method: "get",
    params: data,
  });
}
