<script>
	import {
		checkLogin
	} from "./libs/login";
	import {
		HTTP_REQUEST_URL
	} from './config/app';
	import Auth from './libs/wechat.js';
	import Routine from './libs/routine.js';
	import Apps from './libs/apps.js';
	import {
		mapActions
	} from 'vuex'
	import {checkUpdateVersion} from '@/libs/update.js'
	import watermark from '@/utils/watermark'; //水印

	export default {
		globalData: {
			spid: 0,
			code: 0,
			isLogin: false,
			userInfo: {},
			MyMenus: [],
			windowHeight: 0,
			id: 0
		},
		onLaunch: function(option) {
			let that = this;
			checkUpdateVersion();
			// #ifdef H5
			//判断用户是否已经登录，如果已经登录，添加水印
			if(this.$store.getters.isLogin) {
				var username = that.$store.getters.userInfo.user.nickName;
				var jobNo = that.$store.getters.userInfo.user.jobNo == undefined? "":that.$store.getters.userInfo.user.jobNo;
				//当前年月日  yyyy-MM-dd格式
				var date = new Date();
				var year = date.getFullYear();
				var month = date.getMonth() + 1;
				var day = date.getDate();
				var nowDate = year + '年' + month + '月' + day + '日';
				var markText = username + "<br/>" + "工号：" + jobNo + "<br/>" + nowDate;
				watermark.init({ watermark_txt: markText,
				  watermark_width:130,  
				  watermark_height:100,    
				  watermark_alpha:0.05,
				  watermark_x_space:20,
				  watermark_y_space:20,   
				  watermark_x:0,                     //水印起始位置x轴坐标
				  watermark_y:0,                     //水印起始位置Y轴坐标
				});
			}
			uni.getSystemInfo({
				success: function(res) {
					// 首页没有title获取的整个页面的高度，里面的页面有原生标题要减掉就是视口的高度
					// 状态栏是动态的可以拿到 标题栏是固定写死的是44px
					let height = res.windowHeight - res.statusBarHeight - 44
					// #ifdef H5
					that.globalData.windowHeight = res.windowHeight + 'px'
					// #endif

				}
			});
			// #endif

			// #ifdef MP
			if (HTTP_REQUEST_URL == '') {
				console.error(
					"请配置根目录下的config.js文件中的 'HTTP_REQUEST_URL'\n\n请修改开发者工具中【详情】->【AppID】改为自己的Appid\n\n请前往后台【小程序】->【小程序配置】填写自己的 appId and AppSecret"
				);
				return false;
			}

			// #endif
			// 获取导航高度；
			uni.getSystemInfo({
				success: function(res) {
					that.globalData.navHeight = res.statusBarHeight * (750 / res.windowWidth) + 91;
				}
			});
			// #ifdef MP
			let menuButtonInfo = uni.getMenuButtonBoundingClientRect();
			that.globalData.navH = menuButtonInfo.top * 2 + menuButtonInfo.height / 2;

			// 小程序跳转登录页
			//console.log(this.$store.getters.isLogin);
			if (!this.$store.getters.isLogin) {
				uni.redirectTo({
					url: '/login/login'
				})
			}else{
				uni.switchTab({
					url:'/index/index'
				})
			}
			// #endif
		},
		async mounted() {
			if (this.$store.getters.isLogin && !this.$Cache.get('USER_INFO')) await this.$store.dispatch('USERINFO');
		},
		methods: {},
		onShow: function() {

		},
		onHide: function() {}
	}
</script>

<style lang="scss">
	@import "uview-ui/index.scss";
	@import '@/static/css/iconfont.css';

	/* 重写 checkbox 样式 */
	/* 未选中的 背景样式 */
	checkbox .wx-checkbox-input {
		border-radius: 50%;
		/* 圆角 */
		width: 46rpx;
		/* 背景的宽 */
		height: 46rpx;
		/* 背景的高 */
	}

	/* 选中后的 背景样式 （红色背景 无边框 可根据UI需求自己修改） */
	checkbox .wx-checkbox-input.wx-checkbox-input-checked {
		border: 1rpx solid red;
		background: red;
	}

	/* 选中后的 对勾样式 （白色对勾 可根据UI需求自己修改） */
	checkbox .wx-checkbox-input.wx-checkbox-input-checked::before {
		border-radius: 50%;
		/* 圆角 */
		width: 40rpx;
		/* 选中后对勾大小，不要超过背景的尺寸 */
		height: 40rpx;
		/* 选中后对勾大小，不要超过背景的尺寸 */
		line-height: 40rpx;
		text-align: center;
		font-size: 30rpx;
		/* 对勾大小 30rpx */
		color: #fff;
		/* 对勾颜色 白色 */
		background: transparent;
		transform: translate(-50%, -50%) scale(1);
		-webkit-transform: translate(-50%, -50%) scale(1);
	}

	.btn {
		width: 176rpx;
		height: 60rpx;
		text-align: center;
		line-height: 60rpx;
		color: #fff;
		border-radius: 50rpx;
		font-size: 27rpx;
		margin-top: 20rpx;
		margin-left: 26rpx;
	}

	.btn.cancelBtn {
		border: 1rpx solid rgb(155, 155, 155);
		color: rgb(10, 10, 10);
	}

	.btn.payBtn {
		border: 1rpx solid #FE5155;
		color: red;
	}

	//修改uview默认样式
	.u-cell{
		.u-line{
			border-color:$background-color !important;
		}
	}


	//合同列表和详情样式
	.ledger_simple_card {
		box-shadow: 0 0 30px 0 rgba(153,179,210,0.20);
		-webkit-box-shadow: 0 0 30px 0 rgba(153,179,210,0.20);
		-ms-box-shadow: 0 0 30px 0 rgba(153, 179, 210, 0.20);
		-moz-box-shadow: 0 0 30px 0 rgba(153, 179, 210, 0.20);
		border-radius: 10px;
		margin-top: 15px;
		background-color: #fff;
		position: relative;
		padding: 20px 15px 15px;
	}
	
	.ledger_simple_card .subject_c {
		padding-bottom: 12px;
	}
	
	.status_label {
	    display: inline-block;
	    margin-left: 6px;
	}
	.ledger_simple_info {
		color: #9497A4;
		font-size: 12px;
	}
	.table {
		display: table;
		table-layout: fixed;
		width: 100%;
	}
	
	.table-row {
		display: table-row;
	}
	
	.table-cell {
		display: table-cell;
		vertical-align: top;
	}
	
	.subject_c .subject {
		word-break: break-all;
		margin-right: 70px;
		color: #2A304A;
		font-size: 15px;
		font-weight: 600;
	}
	
	.subject_c .st_account_c {
		line-height: 26px;
		padding-top: 6px;
		font-size: 13px;
		margin-right: 70px;
	}
	
	.st_00, .st_01 {
		color: #FF943E;
	}
	
	.st_00 .st, .st_01 .st {
		background-color: rgba(255, 148, 62, 0.10);
	}
	
	.st_02 {
		color: #9497A4;
	}
	
	.st_02 .st {
		background-color: #F9F9F9;
	}
	
	.st_03 {
		color: #4285F4;
	}
	
	.st_03 .st {
		background-color: rgba(66, 133, 244, 0.10);
	}
	
	.st_account_c .st {
		float: left;
		border-radius: 5px;
		padding: 0 5px;
		font-weight: 600;
	}
	
	.st_account_c .amount {
		word-break: break-all;
	}

</style>
