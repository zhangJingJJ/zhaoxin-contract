import request from "@/utils/request";

// 查询合同类型配置列表
export function listForm(query) {
  return request({
    url: "/system/form/list",
    method: "get",
    params: query,
  });
}

// 查询合同类型配置详细
export function getForm(id) {
  return request({
    url: "/system/form/" + id,
    method: "get",
  });
}

// 新增合同类型配置
export function addForm(data) {
  return request({
    url: "/system/form",
    method: "post",
    data: data,
  });
}

// 修改合同类型配置
export function updateForm(data) {
  return request({
    url: "/system/form",
    method: "put",
    data: data,
  });
}

// 删除合同类型配置
export function delForm(id) {
  return request({
    url: "/system/form/" + id,
    method: "delete",
  });
}

// 可用状态修改
export function changeStatus(id, status) {
  const data = {
    id,
    status,
  };
  return request({
    url: "/system/form/changeStatus",
    method: "put",
    data: data,
  });
}
