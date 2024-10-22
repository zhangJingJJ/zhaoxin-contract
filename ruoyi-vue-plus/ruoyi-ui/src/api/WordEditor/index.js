import request from '@/utils/request'


/**
 * 读取合同文件版本列表
 * @param {string} contractId
 * @returns {*}
 */
export const contractFileVersions =(contractId)=>{
  return request({
    url: `/contract/contractDraftFiles/fileVersions/${contractId}`,
    method: 'get',
    params: {contractId}
  })
}

// 退出协同
export const collabExit = (data)=>{
  return request({
    url: '/contract/collab/exit',
    method: 'post',
    data
  })
}
// 结束协同
export const collabQuit = (contractId)=>{
  return request({
    url: '/contract/collab/quit',
    method: 'put',
    data:{contractId}
  })
}
// 读取协同日志列表
export const collabReord = (contractId)=>{
  return request({
    url: '/contract/collabReord',
    method: 'get',
    params:{contractId}
  })
}
//风险和提醒-列表查询
export const collabInfo = (query)=>{
  return request({
    url: '/contract/collabInfo',
    method: 'get',
    params:query
  })
}
// 获取协同人员列表-(法务角色时含发起人)
export const collabUsers = (contractId)=>{
  return request({
    url: '/contract/collab/collaborators',
    method: 'get',
    params:{contractId}
  })
}
// 风险和提醒-添加接口
export const collabInfoCreate = (data)=>{
  return request({
    url: '/contract/collabInfo',
    method: 'post',
    data
  })
}

/**
 * 发起协同
 * @param contractId
 * @param initRemark
 * @param contractCollaborators
 * @returns {*}
 */
export const synergySend =({contractId,initRemark,contractCollaborators})=>{
  contractCollaborators = JSON.stringify(contractCollaborators)
  return request({
    url: '/contract/collab',
    method: 'post',
    data:{contractId,initRemark,contractCollaborators}
  })
}



/**
 * 风险提醒审查-列表查询
 * @param infoId 风险提醒消息ID
 * @param status 状态 0没有意见 1有意见 2完成审查
 * @param remark 审查意见
 * @returns {*}
 */
export const msgLists =({infoId,page=1})=>{
  return request({
    url: '/contract/collabCheckInfo',
    method: 'get',
    params:{infoId,page}
  })
}

/**
 * 风险提醒审查-添加接口
 * @param infoId 风险提醒消息ID
 * @param status 状态 0没有意见 1有意见 2完成审查
 * @param remark 审查意见
 * @returns {*}
 */
export const msgSend =({infoId,status,remark})=>{
  return request({
    url: '/contract/collabCheckInfo',
    method: 'post',
    data:{infoId,status,remark}
  })
}
/**
 * 消息审批完成
 * @param id 消息ID
 * @param remark 审查意见
 * @returns {*}
 */
export const msgAuditOver =(id)=>{
  return request({
    url: '/contract/collabInfo/complete',
    method: 'post',
    data:{id}
  })
}
/**
 * 消息重新审批
 * @param id 消息ID
 * @param remark 审查意见
 * @returns {*}
 */
export const msgAuditReset =(id)=>{
  return request({
    url: '/contract/collabInfo/reset',
    method: 'post',
    data:{id}
  })
}
/**
 * 修改协同人员
 * @param contractId
 * @param contractCollaborators String ,
 * @returns {*}
 */
export const collabPutUser=({ contractId,contractCollaborators })=>{

  contractCollaborators = JSON.stringify(contractCollaborators)
  return request({
    url: '/contract/collab',
    method: 'put',
    data:{contractId,contractCollaborators}
  })
}
export const getUserOrgALl = (type='userSelect',query={})=>{
  // /conf/treeSelect/userSelect
  return request({
    url: `/conf/treeSelect/${type}`,
    method: 'get',
    params:query
  })
}


export const contractCollabList =(query)=>{
  return request({
    url: '/contract/collab',
    method: 'get',
    params:query
  })
}

// 协同催办
export const PostCollabNotify=({ id })=>{
  // userId = JSON.stringify(userId)
  return request({
    url: '/contract/collabInfo/notify',
    method: 'post',
    data:{id}
  })
}

// 草拟合同
export const PostAddCompareUrl=({contractId,compareUrl,compareId,compareResult})=>{
  // userId = JSON.stringify(userId)
  return request({
    url: '/contract/contractAudit/addCompareUrl',
    method: 'post',
    data:{compareUrl,compareId,contractId,compareResult}
  })
}
 