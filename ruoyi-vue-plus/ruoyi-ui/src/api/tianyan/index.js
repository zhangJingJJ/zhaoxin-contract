import request from '@/utils/request'
// 企业工商详细信息
export function getTycBasicInfo({keyword, forceUpdate}) {
  return request({
    url: '/conf/tyc/basicInfo',
    method: 'get',
    params: {keyword, forceUpdate}
  })
}

// 企业检索
export function searchCompany({keyword}) {
  return request({
    url: '/conf/tyc/searchCompany',
    method: 'get',
    params: {keyword}
  })
}
