import request from '@/utils/request'

// 获取知识管理列表（全部文档）
export function AllList(data) {
  return request({
    url: '/conf/document',
    method: 'get',
    params:data
  })
}
// 添加文件夹
export function Create(data) {
  return request({
    url: `/conf/document`,
    method: 'post',
    data
  })
}
//  删除文件/文件夹
export function Delete(id) {
  return request({
    url: `/conf/document/${id}`,
    method: 'DELETE',
  })
}

//  删除全部文件/文件夹
export function DeleteAll() {
  return request({
    url: `/conf/document/delAll`,
    method: 'DELETE',
  })
}
// 获取知识管理列表（文件夹树）
export function FolderTree(id) {
  return request({
    url: '/conf/document/FolderTree/' + (!!id ? id : 0),
    method: 'get'
  })
}
// 获取文件/文件夹信息
export function DocumentInfo(id) {
  return request({
    url: `/conf/document/${id}`,
    method: 'get',
  })
}
// 修改文件名/文件夹名
export function Update(data) {
  return request({
    url: `/conf/document/${data.id}`,
    method: 'PUT',
    data
  })
}
// 移动文件/文件夹
export function MoveTo(id, toId) {
  return request({
    url: `/conf/document/${id}/Actions/MoveTo/${toId}`,
    method: 'PUT',
  })
}

// 下载文件
export function Download(id) {
  return request({
    url: `/conf/document/Download/${id}`,
    method: 'post'
  })
}
// 分片组装
export function documentMerge(data) {
  return request({
    url: `/conf/document/merge`,
    method: 'post',
    headers: {
      'Content-Type': 'application/x-www-form-urlencoded'
    },
    data
  })
}