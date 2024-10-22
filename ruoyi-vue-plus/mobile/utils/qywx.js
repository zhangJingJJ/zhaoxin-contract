import {
	HTTP_REQUEST_URL,
	HEADER,
	TOKENNAME,
	HEADERPARAMS
} from '@/config/app';
export function initsdk(qywx) {
	let url = window.location.href.split("#")[0]
	uni.request({
		url: HTTP_REQUEST_URL+"/qywx/config" + "?url=" + encodeURIComponent(url), //可能还需要其他参数，请自己与后端协商，这里是为了获取的各种配置项，后端都会处理好，前端只需要使用就可以了
		method: "GET",
		success: (res) => {
			if (res.data.code == 200) {
				let WXConfig = res.data.data
				qywx.config({
					beta: true, // 必须这么写，否则wx.invoke调用形式的jsapi会有问题
					debug: false, // 开启调试模式,调用的所有api的返回值会在客户端alert出来，若要查看传入的参数，可以在pc端打开，参数信息会通过log打出，仅在pc端时才会打印。
					appId: WXConfig.appId, // 必填，企业微信的corpID
					timestamp: WXConfig.timestamp, // 必填，生成签名的时间戳
					nonceStr: WXConfig.noncestr, // 必填，生成签名的随机串
					signature: WXConfig.signature, // 必填，签名，见 附录-JS-SDK使用权限签名算法
					jsApiList: ['previewFile'] // 必填，需要使用的JS接口列表，凡是要调用的接口都需要传进来
				});
				qywx.ready(function(re) {
					//alert("企业微信JSAPI配置成功");
					console.log('re', re)
					// config信息验证后会执行ready方法，所有接口调用都必须在config接口获得结果之后，config是一个客户端的异步操作，所以如果需要在页面加载时就调用相关接口，则须把相关接口放在ready函数中调用来确保正确执行。对于用户触发时才调用的接口，则可以直接调用，不需要放在ready函数中。
				});
				qywx.error(function(err) {
					//alert("企业微信JSAPI配置失败");
					console.log('err', err)
					// config信息验证失败会执行error函数，如签名过期导致验证失败，具体错误信息可以打开config的debug模式查看，也可以在返回的res参数中查看，对于SPA可以在这里更新签名。
				});
			} else {}
		},
		fail: (err) => {
			console.log(err)
		}
	});
}
