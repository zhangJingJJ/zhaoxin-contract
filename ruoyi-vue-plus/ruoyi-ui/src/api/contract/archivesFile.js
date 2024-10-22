import request from "@/utils/request";

// 查询合同归档文档列表
export function listArchivesFile(query) {
  return request({
    url: "/contract/archivesFile/page",
    method: "get",
    params: query,
  });
}

export function pageContract(query) {
  return request({
    url: "/contract/archivesFile/pageContract",
    method: "get",
    params: query,
  });
}

export function pageArchives(query) {
  return request({
    url: "/contract/archivesFile/pageArchives",
    method: "get",
    params: query,
  });
}

export function listArchiveInfos(query) {
  return request({
    url: "/contract/archivesFile/listArchiveInfos",
    method: "get",
    params: query,
  });
}

// 归档文档
export function updateArchive(data) {
  return request({
    url: "/contract/archivesFile/updateArchive",
    method: "post",
    data: data,
  });
}

// 归档合同文档
export function updateArchivesFile(data) {
  return request({
    url: "/contract/archivesFile/updateArchiveFile",
    method: "put",
    data: data,
  });
}

// 删除合同归档文档
export function delArchivesFile(id) {
  return request({
    url: "/contract/archivesFile/" + id,
    method: "delete",
  });
}

// 查询合同归档文档详细
export function getArchivesFile(id) {
  return request({
    url: "/contract/archivesFile/" + id,
    method: "get",
  });
}

// 新增合同归档文档
export function addArchivesFile(data) {
  return request({
    url: "/contract/archivesFile",
    method: "post",
    data: data,
  });
}

export function hide(query) {
  return request({
    url: "/contract/archivesFile/hide",
    method: "get",
    params: query,
  });
}

export function show(query) {
  return request({
    url: "/contract/archivesFile/show",
    method: "get",
    params: query,
  });
}

export function batchArchiveStep1(query) {
  return request({
    url: "/contract/archivesFile/batchArchiveStep1",
    method: "get",
    params: query,
  });
}

export function batchArchiveStep2(query) {
  return request({
    url: "/contract/archivesFile/batchArchiveStep2",
    method: "get",
    params: query,
  });
}
