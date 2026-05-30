import request from '@/utils/request'

// 获取文件配置
export function getConfig(fileid, businessType, contractId, isEdit, isReview=false) {
  return request({
    url: '/wps/weboffice/getConfig',
    method: 'get', 
    params: {_w_fileid:fileid, _w_business_type:businessType, _w_file_role:9, _w_contract_id:contractId, isEdit:isEdit, isReview:isReview, isMobile:'false' }
  })
}

// 获取文件信息
export function getUrl(fileid, businessType, contractId, isEdit, isReview=false) {
  return request({
    url: '/wps/weboffice/geturl',
    method: 'get', 
    params: {_w_fileid:fileid, _w_business_type:businessType, _w_file_role:9, _w_contract_id:contractId, isEdit:isEdit, isReview:isReview, isMobile:'false' }
  })
}
