import request from '@/utils/request'

// 查询草稿箱列表
export function listTemplateStop(query) {
  return request({
    url: '/template/templateStop/list',
    method: 'get',
    params: query
  })
}
// 发布草稿箱
export function rePublishTemplateDrafts(id) {
  return request({
    url: '/template/templateStop/rePublish/' + id,
    method: 'get'
  })
}

