<template>
	<view>
		<view class="doing" v-if="tabbarValue=='doing'">
			<doing ref="doing" />
		</view>
		<view class="done" v-if="tabbarValue=='done'">
			<done ref="done" />
		</view>

		<u-tabbar :value="tabbarValue" @change="tabChange" :fixed="true" :placeholder="true" :safeAreaInsetBottom="true"
			activeColor="#FE5155">
			<u-tabbar-item text="待办任务" icon="file-text" name="doing"></u-tabbar-item>
			<u-tabbar-item text="已办任务" icon="checkmark-circle" name="done"></u-tabbar-item>
		</u-tabbar>
	</view>
</template>

<script>
	import doing from '@/pages/workflow/doing.vue'
	import done from '@/pages/workflow/done.vue'
	import {
		mapGetters
	} from "vuex";
	export default {
		//注册组件
		components: {
			doing,
			done
		},
		computed: mapGetters(['isLogin', 'userInfo', 'uid']),
		data() {
			return {
				tabbarValue: 'doing',
			}
		},
		onShow() {
			this.$nextTick(() => {
				this.$refs.doing.init();
			});
		},
		mounted() {

		},
		methods: {
			tabChange(name) {
				this.tabbarValue = name;
				if (name == "doing") {
					this.$nextTick(() => {
						this.$refs.doing.init();
					});
				}
				if (name == "done") {
					this.$nextTick(() => {
						this.$refs.done.init();
					});
				}
			},
		}
	}
</script>

<style lang="scss">
	page {
		background-color: $background-color;
	}
	
	::v-deep .u-button--primary,.u-tag--primary{
		background-color: $button-one !important;
		border-color: $button-one !important;
	}

	::v-deep .workflow_card {
		background-color: white;
		margin-bottom: 20rpx;
        padding:0 10px;
		.card_title {
			border-bottom: 1px solid $background-color;
			font-size: 28rpx;
			line-height: 80rpx;

			.title-icon {
				color: $color-red;
				padding-right: 10rpx;
			}
		}

		.card_body {
			padding: 20rpx 40rpx 20rpx 40rpx;
			font-size: 26rpx;

			view {
				line-height: 40rpx;
			}
		}
	}
	
</style>
