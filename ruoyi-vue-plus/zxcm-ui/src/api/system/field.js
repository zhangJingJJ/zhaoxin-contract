import request from "@/utils/request";

// 查询全部元素
export function listAllField(query) {
  return request({
    url: "/system/field/listAll",
    method: "get",
    params: query,
  });
}

// 查询元素管理列表
export function listField(query) {
  return request({
    url: "/system/field/list",
    method: "get",
    params: query,
  });
}

// 查询元素管理详细
export function getField(id) {
  return request({
    url: "/system/field/" + id,
    method: "get",
  });
}

// 新增元素管理
export function addField(data) {
  return request({
    url: "/system/field",
    method: "post",
    data: data,
  });
}

// 修改元素管理
export function updateField(data) {
  return request({
    url: "/system/field",
    method: "put",
    data: data,
  });
}

// 删除元素管理
export function delField(id) {
  return request({
    url: "/system/field/" + id,
    method: "delete",
  });
}
