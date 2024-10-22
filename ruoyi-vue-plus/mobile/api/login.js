import request from '@/utils/request'

export function getCodeImg() {
	// wechat/get_logo
	return request.get('/captchaImage', {}, {
		noAuth: true
	});
}

export function login(username, password, code, uuid, tenantId) {
	const data = {
		username,
		password,
		code,
		uuid,
		tenantId
	}
	return request.post('/login', data, {
		noAuth: true
	});

}

// 获取用户租户列表信息
export function getTenantList(userName) {
	return request.get('/getTenants?userName=' + userName, {}, {
		noAuth: true
	});

}
