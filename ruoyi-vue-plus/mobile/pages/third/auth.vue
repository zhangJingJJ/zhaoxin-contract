<template></template>

<script>
import * as dd from 'dingtalk-jsapi';
import { dingdingLogin } from '@/api/qywx';
import { getUserInfo } from '@/api/user.js';
export default {
	name: 'dingdingAuth',
	created() {},
	onLoad(options) {
		uni.showLoading({ title: '登录中' });
		//this.hideNavBar();
		this.doLogin(options.corpId);
	},
	methods: {
		doLogin(corpId) {
			let self = this;
			//alert("获取到的企业id"+corpId);
			dd.ready(function () {
				//alert("钉钉环境准备完毕");
				dd.runtime.permission.requestAuthCode({
					corpId: corpId, // 企业id
					onSuccess: function (info) {
						//alert("钉钉获取用户信息成功");
						dingdingLogin(info.code).then((res) => {
							//alert("钉钉登录成功");
							//实现登录逻辑
							self.$store.commit('LOGIN', {
								token: res.data
							});
							self.getUserInfo();
						});
					}
				});
			});
		},
		hideNavBar() {
			if (dd.env.platform != 'notInDingTalk') {
				dd.biz.navigation.hideBar({
					hidden: true // true：隐藏，false：显示
				});
			}
		},
		/**
		 * 获取个人用户信息
		 */
		getUserInfo: function () {
			let that = this;
			getUserInfo().then((res) => {
				//alert("获取用户信息成功，准备跳转页面");
				uni.hideLoading();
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
		}
	}
};
</script>
