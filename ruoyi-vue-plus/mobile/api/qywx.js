import request from "@/utils/request.js";
export function oauthAdminUrl(oauthCallback) {
	return request.get('/qywx/login/oauthUrl?oauth_callback=' + oauthCallback, {}, {
		noAuth: true
	});
}

export function oauthAdminLogin(code,access_token) {
	return request.get("/qywx/login/oauthLogin?code="+code+'&access_token='+access_token, {}, {
		noAuth: true
	});
}

// 驳回列表
export function backTasks(code,access_token) {
	return request.get("/activiti/process/backTasks?processInstanceId="+code+'&taskId='+access_token, {}, {
		noAuth: true
	});
}

// 驳回节点
export function jumpTo(instanceId,taskId,tval,toTaskName,txt,rejectConfig) {
	const data = {
		processInstanceId: instanceId,
		taskId: taskId,
		toTaskId: tval,
		toTaskName: toTaskName,
		comment:txt,
		rejectConfig: rejectConfig
	};
	return request.post('/activiti/process/jumpTo', data);
}

export function dingdingLogin(code) {
	return request.get("/syncData/oauth/dingtalk/mobileLogin?code="+code, {}, {
		noAuth: true
	});
}