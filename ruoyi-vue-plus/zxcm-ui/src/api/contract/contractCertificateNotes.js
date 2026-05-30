import request from '@/utils/request'

// 查询合同用印记录列表
export function listSaelNotes(query) {
  return request({
    url: '/contract/certificateNotes/list',
    method: 'get',
    params: query
  })
}

// 查询合同用印记录详细
export function getSaelNotes(id) {
  return request({
    url: '/contract/saelNotes/' + id,
    method: 'get'
  })
}

// 新增合同用印记录
export function addSaelNotes(data) {
  return request({
    url: '/contract/saelNotes',
    method: 'post',
    data: data
  })
}

// 修改合同用印记录
export function updateSaelNotes(data) {
  return request({
    url: '/contract/saelNotes',
    method: 'put',
    data: data
  })
}

// 删除合同用印记录
export function delSaelNotes(id) {
  return request({
    url: '/contract/saelNotes/' + id,
    method: 'delete'
  })
}
