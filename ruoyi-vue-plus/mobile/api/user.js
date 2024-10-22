import request from "@/utils/request.js";
import Cache from "@/utils/cache.js"
/**
 * 获取用户信息
 * 
 */
export function getUserInfo() {
	return request.get('/getInfo', {});
}

/**
 * 用户解绑
 * 
 */
export function unbind() {
	return request.get('unbind', {});
}
