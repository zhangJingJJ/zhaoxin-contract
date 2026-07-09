import request from '@/utils/request'

// 同步钉钉组织与用户到本系统
export function syncDingUser(query) {
  return request({
    url: '/syncData/user/synDingDeptToSys',
    method: 'get',
    params: query
  })
}
