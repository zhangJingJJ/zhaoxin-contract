import request from "@/utils/request";

// 查询履约范例配置列表
export function listFulfilTemplate(query) {
  return request({
    url: "/conf/fulfilTemplate/list",
    method: "get",
    params: query,
  });
}

// 查询所有履约范例
export function listAllFulfilTemplate(query) {
  return request({
    url: "/conf/fulfilTemplate/allList",
    method: "get",
    params: query,
  });
}

// 查询履约范例配置详细
export function getFulfilTemplate(id) {
  return request({
    url: "/conf/fulfilTemplate/" + id,
    method: "get",
  });
}

// 新增履约范例配置
export function addFulfilTemplate(data) {
  return request({
    url: "/conf/fulfilTemplate",
    method: "post",
    data: data,
  });
}

// 修改履约范例配置
export function updateFulfilTemplate(data) {
  return request({
    url: "/conf/fulfilTemplate",
    method: "put",
    data: data,
  });
}

// 删除履约范例配置
export function delFulfilTemplate(id) {
  return request({
    url: "/conf/fulfilTemplate/" + id,
    method: "delete",
  });
}
