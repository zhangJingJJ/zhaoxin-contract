import request from '@/utils/request'

// 查询超期提醒详细
export function getOverdueRemind(id) {
  return request({
    url: '/conf/overdueRemind/' + id,
    method: 'get'
  })
}
// 新增超期提醒
export function addOverdueRemind(data) {
  return request({
    url: '/conf/overdueRemind',
    method: 'post',
    data: data
  })
}
// 修改超期提醒
export function updateOverdueRemind(data) {
  return request({
    url: '/conf/overdueRemind',
    method: 'put',
    data: data
  })
}

