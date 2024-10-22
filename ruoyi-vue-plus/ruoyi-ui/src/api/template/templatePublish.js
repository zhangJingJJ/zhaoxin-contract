import request from "@/utils/request";

// 查询草稿箱列表
export function listTemplatePublish(query) {
  return request({
    url: "/template/templatePublish/list",
    method: "get",
    params: query,
  });
}
// 发布草稿箱
export function stopTemplateDrafts(id) {
  return request({
    url: "/template/templatePublish/stop/" + id,
    method: "get",
  });
}

// 发起新版本
export function addNewVersion(data) {
  return request({
    url: "/template/templatePublish/newVersion",
    method: "post",
    data: data,
  });
}

// 获取版本列表
export function versionList(query) {
  return request({
    url: "/template/templatePublish/versionList",
    method: "get",
    params: query,
  });
}

// 更换版本
export function changeVersion(query) {
  return request({
    url: "/template/templatePublish/changeVersion",
    method: "get",
    params: query,
  });
}
