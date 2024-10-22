import request from '@/utils/request'

// 获取文件信息
export function templateText(fileid, businessType, contractId) {
  return request({
    url: '/wps/weboffice/geturl',
    method: 'get', 
    params: {_w_fileid:fileid, _w_business_type:businessType, _w_file_role:9, _w_contract_id:contractId }
  })
}
