import request from "@/utils/request";

// 查询待办履约任务列表
export function listTodoFulfilTask(query) {
  return request({
    url: "/contract/fulfilTask/todoList",
    method: "get",
    params: query,
  });
}

// 查询已完成的履约任务列表
export function listDoneFulfilTask(query) {
  return request({
    url: "/contract/fulfilTask/doneList",
    method: "get",
    params: query,
  });
}

// 更换履约范例
export function changeTemplate(query) {
  return request({
    url: "/contract/fulfilTask/selectTemplate",
    method: "get",
    params: query,
  });
}

// 更新节点数据
export function updateNode(contractId, data) {
  return request({
    url: "/contract/fulfilTask/updateNode?contractId=" + contractId,
    method: "post",
    data: data,
  });
}

// 更新节点数据
export function completeNode(nodeId) {
  return request({
    url: "/contract/fulfilTask/completeNode?nodeId=" + nodeId,
    method: "post",
  });
}

//更新任务数据
export function updateTask(contractId, data) {
  return request({
    url: "/contract/fulfilTask/updateTask?contractId=" + contractId,
    method: "post",
    data: data,
  });
}

//更换任务执行人
export function changeAssignee(data) {
  return request({
    url: "/contract/fulfilTask/changeAssignee",
    method: "post",
    data: data,
  });
}

//完成任务
export function completeTask(data) {
  return request({
    url: "/contract/fulfilTask/completeTask",
    method: "post",
    data: data,
  });
}

//查询任务json
export function getTaskJson(contractId) {
  return request({
    url: "/contract/fulfilTask/taskJson?contractId=" + contractId,
    method: "get",
  });
}

// 删除履约任务
export function delFulfilTask(id) {
  return request({
    url: "/contract/fulfilTask/" + id,
    method: "delete",
  });
}

// 查询待办计划列表
export function listTodoPlan(query) {
  return request({
    url: "/contract/fulfilTask/todoPlanList",
    method: "get",
    params: query,
  });
}

// 查询已完成计划列表
export function listDonePlan(query) {
  return request({
    url: "/contract/fulfilTask/donePlanList",
    method: "get",
    params: query,
  });
}


// 查询下属办理的任务
export function deptTaskList(query) {
  return request({
    url: "/contract/fulfilTask/deptTaskList",
    method: "get",
    params: query,
  });
}


// 查询我管理的任务
export function myPlanList(query) {
  return request({
    url: "/contract/fulfilTask/myPlanList",
    method: "get",
    params: query,
  });
}


// 查询已完成计划列表
export function deptPlanList(query) {
  return request({
    url: "/contract/fulfilTask/deptPlanList",
    method: "get",
    params: query,
  });
}
