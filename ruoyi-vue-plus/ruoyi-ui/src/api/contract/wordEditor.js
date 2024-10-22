import request from "@/utils/request";
// 根据合同分类ID获取合同信息
export function draftInfo(id) {
  return request({
    url: `/template/templateElement/${id}`,
    method: "get",
    // params: query
  });
}
export function draftElementInfo(id) {
  return request({
    url: `/template/templateElement/${id}`,
    method: "get",
    // params: query
  });
}

export function tempalteCluases(id) {
  return request({
    url: `/template/templateElement/templateClause/${id}`,
    method: "get",
    // params: query
  });
}

export function draftElementALl(templateId) {
  return request({
    url: `/template/templateElement/list`,
    method: "get",
    params: { templateId },
  });
}

export function draftElementRemove(id) {
  return request({
    url: `/template/templateElement/${id}`,
    method: "delete",
    // params: query
  });
}
export function draftElementUpdate(data) {
  return request({
    url: `/template/templateElement`,
    method: "put",
    data,
  });
}
export function draftElementCreate(data) {
  return request({
    url: `/template/templateElement`,
    method: "post",
    data,
  });
}
// 获取字段列表
export function listFields(query) {
  return request({
    url: `/system/field/getAllInputType`,
    method: "get",
    params: query,
  });
}

// 获取字段列表
export function listClauseType(query = {}) {
  return request({
    url: `/template/templateClauseType/getAllClauseType`,
    method: "get",
    params: query,
  });
}
export function listClause(query) {
  return request({
    url: `/template/templateClause/list`,
    method: "get",
    params: query,
  });
}
export function listSubjectFields(query) {
  return request({
    url: `/system/field/listSubjectFields`,
    method: "get",
    params: query,
  });
}

