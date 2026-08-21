import request from '@/utils/request'

// 查询草稿箱列表
export function listTemplateDrafts(query) {
  return request({
    url: '/template/templateDrafts/list',
    method: 'get',
    params: query
  })
}
// 查询草稿箱列表
export function listAllTemplateDrafts(query) {
  return request({
    url: '/template/templateDrafts/queryList',
    method: 'get',
    params: query
  })
}
// 查询草稿箱详细
export function getTemplateDrafts(id) {
  return request({
    url: '/template/templateDrafts/' + id,
    method: 'get'
  })
}

// 查询模板详情（全部文件）
export function getTemplateDraftsDetail(id) {
    return request({
        url: '/template/templateDrafts/details/' + id,
        method: 'get'
    })
}

// 新增草稿箱
export function addTemplateDrafts(data) {
  return request({
    url: '/template/templateDrafts',
    method: 'post',
    data: data
  })
}

// 发布草稿箱
export function publishTemplateDrafts(id) {
  return request({
    url: '/template/templateDrafts/publish/' + id,
    method: 'get'
  })
}
// 修改草稿箱
export function updateTemplateDrafts(data) {
  return request({
    url: '/template/templateDrafts',
    method: 'put',
    data: data
  })
}

// 删除草稿箱
export function delTemplateDrafts(id) {
  return request({
    url: '/template/templateDrafts/' + id,
    method: 'delete'
  })
}
