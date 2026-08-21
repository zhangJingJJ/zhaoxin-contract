const DEPT_MAINTENANCE_GUIDE = '请联系管理员在【人员组织管理 > 部门管理】中检查部门类型、层级和负责人。'

const deptTypeNames = {
  company: '公司',
  dept: '部门',
  childDept: '子部门'
}

function normalizeDeptMessage(text) {
  const missingParent = text.match(/^查找用户的直属部门，类型是(.+)的部门失败$/)
  if (missingParent) {
    const typeName = deptTypeNames[missingParent[1]] || '对应组织'
    return `未找到发起人所属的${typeName}，审批暂时无法提交。${DEPT_MAINTENANCE_GUIDE}`
  }

  if (text === '该用户不归属于任何部门，无法发起审批') {
    return `未找到发起人所属的部门，审批暂时无法提交。${DEPT_MAINTENANCE_GUIDE}`
  }

  if (text === '该用户不归属于任何公司，无法发起审批') {
    return `未找到发起人所属的公司，审批暂时无法提交。${DEPT_MAINTENANCE_GUIDE}`
  }

  const missingLeader = text.match(/^(部门|公司)'(.+)'未指定负责人$/)
  if (missingLeader) {
    return `“${missingLeader[2]}”还没有设置负责人，审批暂时无法提交。${DEPT_MAINTENANCE_GUIDE}`
  }

  const invalidLeader = text.match(/^(部门|公司)'(.+)'的负责人数据异常$/)
  if (invalidLeader) {
    return `“${invalidLeader[2]}”设置的负责人账号不存在，审批暂时无法提交。请联系管理员重新选择负责人。`
  }

  const disabledLeader = text.match(/^(部门|公司)'(.+)'的负责人已被禁用$/)
  if (disabledLeader) {
    return `“${disabledLeader[2]}”的负责人账号已停用，审批暂时无法提交。请联系管理员更换为有效负责人。`
  }

  return ''
}

const messageRules = [
  {
    test: /获取下一个审批人数据出错|Unknown property/,
    message: '找不到下一位审批人，审批暂时无法继续。请联系管理员检查流程审批节点、岗位成员或部门负责人配置。'
  },
  {
    test: /^流程处理失败$/,
    message: '审批处理失败，请稍后重试；如果仍然失败，请联系管理员检查流程配置。'
  },
  {
    test: /^发起流程失败$/,
    message: '发起审批失败，请稍后重试；如果仍然失败，请联系管理员检查流程配置。'
  },
  {
    test: /^抄送功能暂未实现，请不要选择抄送$|^对不起，该方法暂未实现$/,
    message: '当前版本暂不支持抄送节点，请先删除抄送节点后再保存流程。'
  },
  {
    test: /^暂未实现$/,
    message: '当前版本暂不支持该流程节点，请删除该节点或改为审批节点后重新保存。'
  },
  {
    test: /^请求的参数不合法$/,
    message: '审批人设置不完整，请重新选择审批人或审批角色后保存流程。'
  },
  {
    test: /^json数据格式错误，父节点没有condition，这个不该是empty$/,
    message: '流程条件设置不完整，请检查分支条件后重新保存。'
  }
]

export function normalizeUserMessage(message) {
  if (message === undefined || message === null) {
    return message
  }

  const text = String(message)
  const deptMessage = normalizeDeptMessage(text)
  if (deptMessage) {
    return deptMessage
  }

  const rule = messageRules.find(item => item.test.test(text))
  return rule ? rule.message : text
}
