import request from "@/utils/request";

// 获取编码
export function getBillCode(code, query) {
  return request({
    url: "/conf/billRule/getBillNumber/" + code,
    method: "get",
    params: query,
  });
}

// 删除编码缓存
export function useBillCode(code, query) {
  return request({
    url: "/conf/billRule/useBillNumber" + code,
    method: "get",
    params: query,
  });
}

// 查询编号规则列表
export function listBillRule(query) {
  return request({
    url: "/conf/billRule/list",
    method: "get",
    params: query,
  });
}

// 查询编号规则详细
export function getBillRule(id) {
  return request({
    url: "/conf/billRule/" + id,
    method: "get",
  });
}

// 新增编号规则
export function addBillRule(data) {
  return request({
    url: "/conf/billRule",
    method: "post",
    data: data,
  });
}

// 修改编号规则
export function updateBillRule(data) {
  return request({
    url: "/conf/billRule",
    method: "put",
    data: data,
  });
}

// 删除编号规则
export function delBillRule(id) {
  return request({
    url: "/conf/billRule/" + id,
    method: "delete",
  });
}
