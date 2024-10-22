<template>
	<view class="container">
		<view class="logo-wrapper">
			<view class="logo">
				<image :src="src"></image>
			</view>
			<view class="title">登录合同管理系统</view>
		</view>
		<view style="width: 80%; margin: 0 auto">
			<u-form :model="form" ref="uForm" class="form">
				<u-form-item label="" prop="username" labelWidth="30" leftIcon="man-add">
					<u-input v-model="form.username" class="form-item" placeholder="请输入账号" @blur="handleUserNameBlur" />
				</u-form-item>
				<u-form-item label="" prop="password" labelWidth="30" leftIcon="lock">
					<u-input v-model="form.password" :password="true" class="form-item" placeholder="请输入密码" />
				</u-form-item>
				<u-form-item label="" prop="tenantId" labelWidth="30" leftIcon="grid-fill" v-if="tenantList.length > 1">
					<uni-data-select v-model="form.tenantId" :localdata="tenantList" @change="change"></uni-data-select>
				</u-form-item>
				<u-form-item label="" prop="code" labelWidth="30" leftIcon="level">
					<u-input v-model="form.code" class="form-item" placeholder="请输入验证码" />
					<u--image :showLoading="true" :src="codeUrl" width="80px" height="30px" @click="getCode" slot="right" style="margin-left: 10px"></u--image>
				</u-form-item>
			</u-form>
		</view>
		<u-button type="primary" @tap="userLogin" shape="circle" class="customeStyle" text="登录"></u-button>
	</view>
</template>

<script>
import Routine from '@/libs/routine';
import wechat from '@/libs/wechat';
import { getCodeImg, login, getTenantList } from '@/api/login';
import { getUserInfo } from '@/api/user.js';
export default {
	data() {
		return {
			src: '/static/img/light-red-logo.png',
			codeUrl: '',
			authKey: '',
			isPhoneBox: false,
			tenantList: [],
			form: {
				username: '',
				password: '',
				rememberMe: false,
				tenantId: '',
				code: '',
				uuid: ''
			},
			loginRules: {
				username: [
					{
						required: true,
						trigger: 'blur',
						message: '请输入您的账号'
					}
				],
				password: [
					{
						required: true,
						trigger: 'blur',
						message: '请输入您的密码'
					}
				],
				code: [
					{
						required: true,
						trigger: 'change',
						message: '请输入验证码'
					}
				]
			}
		};
	},
	onReady() {
		//onReady 为uni-app支持的生命周期之一
		this.$refs.uForm.setRules(this.loginRules);
	},
	created() {
		this.getCode();
	},
	methods: {
		change() {},
		getCode() {
			getCodeImg().then((res) => {
				this.captchaOnOff = res.data.captchaOnOff === undefined ? true : res.data.captchaOnOff;
				if (this.captchaOnOff) {
					this.codeUrl = 'data:image/gif;base64,' + res.data.img;
					this.form.uuid = res.data.uuid;
				}
			});
		},
		handleUserNameBlur() {
			this.focusCase1 = false;
			getTenantList(this.form.username).then((response) => {
				if (response.data.length == 0) {
					return; //用户不存在
				} else if (response.data.length == 1) {
					this.form.tenantId = response.data[0].tenantId;
				} else {
					var tenantList = [];
					//将 tanantList数据转为 text value格式
					response.data.forEach((item) => {
						tenantList.push({
							text: item.name,
							value: item.tenantId
						});
					});

					this.tenantList = tenantList;
					this.form.tenantId = response.data[0].tenantId;
				}
			});
		},
		bindPhoneClose: function () {
			this.isPhoneBox = false;
		},
		/**
		 * 获取个人用户信息
		 */
		getUserInfo: function () {
			let that = this;
			getUserInfo().then((res) => {
				uni.hideLoading();
				that.userInfo = res.data;
				that.$store.commit('UPDATE_USERINFO', res.data);
				that.$util.Tips(
					{
						title: '登录成功',
						icon: 'success'
					},
					{
						tab: 4,
						url: '/pages/index/dashboard'
					}
				);
			});
		},
		userLogin: function () {
			let self = this;
			uni.showLoading({
				title: '正在登录中'
			});

			this.$refs.uForm
				.validate()
				.then((res) => {
					if (!this.form.tenantId) {
						if (this.tenantList.length > 0) {
							uni.showToast({
								title: '请选择租户',
								icon: 'none',
								duration: 2000
							});
							return;
						}
						getTenantList(this.form.username).then((res) => {
							if (res.data.length == 0) {
								uni.showToast({
									title: '账户不存在',
									icon: 'none',
									duration: 2000
								});
								uni.hideLoading();
								return;
							} else if (res.data.length >= 1) {
								this.form.tenantId = res.data[0].tenantId;
							}
							this.doLogin();
						});
					} else {
						this.doLogin();
					}
				})
				.catch((errors) => {
					//console.log(errors);
					uni.hideLoading();
				});
		},
		doLogin() {
			let self = this;
			login(this.form.username, this.form.password, this.form.code, this.form.uuid, this.form.tenantId)
				.then((res) => {
					//登录操作
					uni.hideLoading();
					self.$store.commit('LOGIN', {
						token: res.data.token
					});
					this.getUserInfo();
				})
				.catch((errors) => {
					//更新验证码
					this.getCode();
					//console.log(errors);
					uni.hideLoading();
				});
		}
	}
};
</script>

<style>
page {
	height: 100% !important;
}

.container {
	width: 100%;
	height: 100%;
	display: block;
}

.button {
	width: 80%;
	margin: 0 10% 2% 10%;
}

.logo-wrapper {
	height: 30%;
	display: flex;
	flex-direction: column;
	align-items: center;
	justify-content: center;
	position: relative;
}

.logo {
	width: 140rpx;
	height: 140rpx;
	background: #fff;
	border-radius: 5px;
	overflow: hidden;
	display: flex;
	align-items: center;
	justify-content: center;
	margin-bottom: 32rpx;
}

.logo image {
	width: 100%;
	height: 100%;
}

.logo-wrapper .title {
	font-size: 35rpx;
	line-height: 40rpx;
	color: rgb(51, 51, 51);
}

.logo-wrapper .txt {
	font-size: 35rpx;
	line-height: 40rpx;
	color: rgb(205, 205, 205);
	margin-top: 20rpx;
}

.customeStyle {
	width: 80%;
	margin: 50px 10% 2% 10%;
	background: #fe5155 !important;
	border: #fe5155 !important;
}

::v-deep .u-form-item__body {
	padding: 3px 0 !important;
}
.myselect {
	padding: 6px 9px;
	border-radius: 4px;
	font-size: 14px;
	color: #303133;
	line-height: 26px;
}

.custom-select {
	width: 100%;
	padding: 10px;
	border: 1px solid #ccc;
	border-radius: 5px;
	font-size: 16px;
	cursor: pointer;
	-webkit-appearance: none; /* 移除iOS默认样式 */
	-moz-appearance: none; /* 移除Firefox默认样式 */
	appearance: none; /* 移除其他默认样式 */
}
.custom-option {
	background-color: white;
	padding: 5px;
	border: 1px solid transparent;
}
</style>
