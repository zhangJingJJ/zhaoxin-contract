import request from "@/utils/request.js";
import Cache from "@/utils/cache.js"

// 查询
export function listBook(query) {
	var queryStr = tansParams(query);
	return request.get('/contract/contractBook/list?' + queryStr);
}

export function getContractInfo(id) {
	return request.get('/contract/contractDetail/mobileDetail?id=' + id);
}

export function listSeal(query) {
	var queryStr = tansParams(query);
	return request.get('/contract/seal/allList?' + queryStr);
}

export function getChangeDetail(id) {
	return request.get('/contract/changeForm/mobile/' + id);
}

//获取用印明细
export function getSealDetail(id) {
	return request.get('/contract/seal/getSeal/' + id);
}

// 确认签署
export function applyStampPass(data) {
	return request.post('/contract/seal/sealRegisterPass', data);
}

// 拒绝签署
export function applyStampRefuse(data) {
	return request.post('/contract/seal/sealRegisterRefuse', data);
}

// 复核列表
export function listReview(query) {
	var queryStr = tansParams(query);
	return request.get('/contract/review/all?' + queryStr);
}

// 复核通过
export function applyReviewPass(data) {
	return request.post('/contract/review/reviewPass', data);
}

// 复核不通过
export function applyReviewRefuse(data) {
	return request.post('/contract/review/reviewRefuse', data);
}

// 首页数据
export function dashboard(){
	return request.get('/contract/dashboard/contractCount');
}


/**
 * 参数处理
 * @param {*} params  参数
 */
export function tansParams(params) {
	let result = "";
	for (const propName of Object.keys(params)) {
		const value = params[propName];
		var part = encodeURIComponent(propName) + "=";
		if (value !== null && typeof value !== "undefined") {
			if (typeof value === "object") {
				for (const key of Object.keys(value)) {
					if (value[key] !== null && typeof value[key] !== "undefined") {
						let params = propName + "[" + key + "]";
						var subPart = encodeURIComponent(params) + "=";
						result += subPart + encodeURIComponent(value[key]) + "&";
					}
				}
			} else {
				result += part + encodeURIComponent(value) + "&";
			}
		}
	}
	return result;
}