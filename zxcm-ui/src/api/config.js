import request from '@/utils/request'

// 获取路由
export const getConfig = () => {
  return request({
    url: '/common/config',
    method: 'get'
  })
}