import request from '@/utils/request'
// 协同过程中参与人-更新
export function PutCollabParter(data) {
  return request({
    url: '/contract/collabParter',
    method: 'put',
    data
  })
}
// 协同过程中参与人-保存
export function PostCollabParter(data) {
  return request({
    url: '/contract/collabParter',
    method: 'post',
    data
  })
}
// 协同过程中参与人-删除
export function DeleteCollabParter(id) {
  return request({
    url: `/contract/collabParter/${id}`,
    method: 'delete',
  })
}

// 协同过程中参与人-明细
export function GetOneCollabParter(id) {
  return request({
    url: `/contract/collabParter/get/${id}`,
    method: 'get',
  })
}

// 协同过程中参与人-列表
export function GetListCollabParter(query) {
  return request({
    url: `/contract/collabParter/list`,
    method: 'get',
    params: query
  })
}
// 协同审批人员获取-法务财务人员
export function GetOneCollabChecker() {
  return request({
    url: `/contract/collabChecker/get`,
    method: 'get'
  })
}
// 协同审批人员更新-法务专员/财务专员/法务科长
export function PutCollabChecker(data) {
  return request({
    url: '/contract/collabChecker',
    method: 'put',
    data
  })
}

// 协同是否显示按钮
export function GetCheckStatus(contractId) {
  return request({
    url: '/contract/collab/getCheckStatus',
    method: 'get',
    params:{contractId}
  })
}
/**
 * 催办-针对协同人得催办
 * @param userId
 * @param contractId
 * @returns {*}
 * @constructor
 */
export function PostCollabNotify({userId,contractId}) {
  return request({
    url: '/contract/collab/notify',
    method: 'post',
    data:{userId,contractId}
  })
}

/**
 * 协同审批通过
 * @param contractId
 * @returns {*}
 * @constructor
 */
export function PostCollabPass(contractId) {
  return request({
    url: '/contract/collab/pass',
    method: 'post',
    data:{contractId}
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

//

export const getTemplateFiles = ({templateId})=>{
  return request({
    url: `/yzFile/templateFiles`,
    method: 'get',
    params: { templateId }
  })
}


export const contractCollabList =(query)=>{
  return request({
    url: '/contract/collab',
    method: 'get',
    params:query
  })
}

/**
 * 获取默认已选协同人
 * @param {string} contractId The first value
 */
export function defaultCollaborators(contractId) {
  return request({
    url: "/contract/contractDraft/defaultCollaborators",
    method: "get",
    params: {contractId},
  });
}

// // 协同催办
// export const PostCollabNotify=({ id })=>{
//   // userId = JSON.stringify(userId)
//   return request({
//     url: '/contract/collabInfo/notify',
//     method: 'post',
//     data:{id}
//   })
// }

// 查询待我协同的合同
export function listDraftCoordination(query) {
  return request({
    url: '/contract/collab',
    method: 'get',
    params: query
  })
}