import request from "@/utils/request";

// 查询合同草拟列表
export function listContract(query) {
  return request({
    url: "/contract/iCreated/list",
    method: "get",
    params: query,
  });
}