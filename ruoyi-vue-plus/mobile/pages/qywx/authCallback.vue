<template>

</template>

<script>
	import {
		oauthAdminLogin
	} from "@/api/qywx";
	import {
		getUserInfo
	} from '@/api/user.js'
	export default {
		name: "AuthCallback",
		created() {
			uni.showLoading();
		},
		onLoad: function(options) {
			this.authLogin(options.code);
		},
		computed: {
			url() {
				return window.location.href;
			},
		},
		methods: {
			authLogin(code) {
				let self = this;
				oauthAdminLogin(code).then((res) => {
					//实现登录逻辑
					self.$store.commit('LOGIN', {
						token: res.data.loginToken
					});
					this.getUserInfo();
				});
			},
			/**
			 * 获取个人用户信息
			 */
			getUserInfo: function() {
				let that = this;
				getUserInfo().then(res => {
					uni.hideLoading();
					that.$store.commit("UPDATE_USERINFO", res.data);
					that.$util.Tips({
						title: '登录成功',
						icon: 'success'
					}, {
						tab: 4,
						url:'/pages/workflow/index'
					})
				});
			},
		},
	};
</script>
