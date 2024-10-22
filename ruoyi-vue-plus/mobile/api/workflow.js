import request from "@/utils/request.js";
import Cache from "@/utils/cache.js"
/**
 * doing
 * 
 */
export function getDoing(pageNum, pageSize, searchKey) {
	var flowType = "&searchFlow%5B0%5D=audit&searchFlow%5B1%5D=change&searchFlow%5B2%5D=stamp";
	var isApplyTask = "&applyUserTask=false";
	return request.get('/activiti/process/taskList?pageSize=' + pageSize + '&pageNum=' + pageNum + flowType + '&searchKey=' +
		searchKey + isApplyTask);
}

/**
 * 
 */
export function getDone(pageNum, pageSize, searchKey) {
	var flowType = "&searchFlow%5B0%5D=audit&searchFlow%5B1%5D=change&searchFlow%5B2%5D=stamp";
	var isApplyTask = "&applyUserTask=false";
	return request.get('/activiti/process/taskDoneList?pageSize=' + pageSize + '&pageNum=' + pageNum + flowType + '&searchKey=' +
		searchKey + isApplyTask);
}

export function getAuditInfo(instanceId, contractId) {
	return request.get('/contract/contractDetail/auditMobile?instanceId=' + instanceId + '&contractId=' + contractId);
}

export function auditgetAuditInfo(id) {
	return request.get('/contract/contractDetail/audit?stampInstanceId=' + id);
}

export function getSeal(id) {
	return request.get('/contract/contractAudit/getSeal/' + id);
}

export function getChangeInfo(id) {
	return request.get('/contract/changeForm/instance/' + id);
}

export function getFileSize(id) {
	return request.get('/conf/file/info/' + id);
}

export function reject(instanceId, taskId, comment) {
	const variables = {
		comment: "【拒绝】" + comment,
		pass: "false",
	};
	return request.post('/activiti/process/reject', {
		instanceId: instanceId,
		taskId: taskId,
		variables: JSON.stringify(variables),
	});
}

export function approval(instanceId, taskId, comment) {
	const variables = {
		comment: "【同意】" + comment,
		pass: "true",
	};
	return request.post('/activiti/process/complete', {
		instanceId: instanceId,
		taskId: taskId,
		variables: JSON.stringify(variables),
	});
}

export function batchApproval(rows, comment) {
	const variables = {
		comment: "【同意】" + comment,
		pass: "true",
	};
	return request.post('/activiti/process/batchComplete', {
		rows: rows,
		variables: JSON.stringify(variables),
	});
}

export function getConfig(instanceId, taskId) {
	return request.get('/activiti/process/taskConfig?processInstanceId='+instanceId+"&taskId="+taskId);
}

export function userList() {
	return request.get('/workflow/treeSelect/userSelect')
}

//流程转办
export function delegate(instanceId, taskId, userName) {
	return request.post('/activiti/process/delegate?taskId='+taskId+'&instanceId='+instanceId+'&delegateToUser='+userName)
}

//获取流转记录
export function listHistory(instanceId) {
	const data = {
		pageNum: 1,
		pageSize: 999,
		processInstanceId: instanceId
	};
	return request.post('/activiti/process/listHistory', data);
}

// 获取文件信息
export function getUrl(fileid, businessType, contractId, isEdit, isReview=false) {
  return request.get('/wps/weboffice/geturl',
     {_w_fileid:fileid, _w_business_type:businessType, _w_file_role:9, _w_contract_id:contractId, isEdit:isEdit, isReview:isReview, isMobile:'true' }
  )
}

// 文档转pdf 
export function listPdf(data) {
  return request.post("/conf/file/pdf/listPdf", data);
}

// 文件下载pdf版本
export function getPdf(fileid, contractId) {
  return request.get('/conf/file/mobilePreview',
     {fileId:fileid, contractId:contractId, contractName:'' }
  )
}