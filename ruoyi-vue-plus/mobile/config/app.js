//let domain = 'http://ht.scs56.com/prod-api'
// let domain_tyrz = 'https://htxxpt.henetc.edu.cn/prod-api/'

// let domain = ''
// if (process.env.NODE_ENV === 'development') {
// 	domain = 'http://10.16.0.165:8990'
// 	console.log('bendi');
// } else {
// 	console.log('生产');
// 	domain = '/prod-api'
// }

//let domain = '/prod-api'
let domain = '/prod-api'
// /prod-api
// http://10.16.0.165:8990
// 192.168.1.106
module.exports = {
	// 请求域名 格式： https://您的域名
	// #ifdef MP
		HTTP_REQUEST_URL: domain,
	// #endif
	// #ifdef H5
		//H5接口是浏览器地址
		// HTTP_REQUEST_URL: window.location.protocol+"//"+window.location.host,
		// http://api.java.crmeb.net:20001
		HTTP_REQUEST_URL:domain,
	// #endif
	
	HEADER:{
		'content-type': 'application/json'
	},
	HEADERPARAMS:{
		'content-type': 'application/x-www-form-urlencoded'
	},
	// 会话密钥名称 请勿修改此配置
	TOKENNAME: 'Token',
	// 缓存时间 0 永久
	EXPIRE:0,
	//分页最多显示条数
	LIMIT: 10
};
