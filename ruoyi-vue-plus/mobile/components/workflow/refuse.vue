<template>
	<u-popup :show="visible" mode="bottom" @close="close" border-radius="14">
		<div style="padding:20px;">
			<u--form labelPosition="left" labelWidth="80" :model="model1" ref="uForm">
				<u-form-item label="拒绝意见" prop="txt" borderBottom ref="item1">
					<u--input v-model="model1.txt" border="none" placeholder="请输入拒绝意见"></u--input>
				</u-form-item>
			</u--form>
			<u-button type="primary" :disabled="isSubmit" style="margin-top:40px;" @tap="submit">确认拒绝</u-button>
		</div>
	</u-popup>
</template>

<script>
	import {
		reject,
	} from "@/api/workflow.js";
	export default {
		data() {
			return {
				instanceId: undefined,
				taskId: undefined,
				visible: false,
				model1: {
				},
				isSubmit: false,
			}
		},
		methods: {
			close() {
				this.visible = false;
			},
			show(instanceId, taskId) {
				this.visible = true;
				this.instanceId = instanceId;
				this.taskId = taskId;
			},
			submit() {
				this.isSubmit = true;
				if (this.model1.txt) {
					this.refuse();
				} else {
					uni.showToast({
						title: '拒绝必填',
						icon: 'error',
						duration: 2000
					});
					this.isSubmit = false;
				}
			},
			async refuse() {
				uni.showLoading({
					title: '提交中'
				});
				await reject(this.instanceId, this.taskId, this.model1.txt).then(res => {
					uni.hideLoading();
					this.refuseShow = false;
					this.$util.Tips({
						title: '处理成功',
						icon: 'success'
					}, {
						tab: 3,
						url: '/pages/workflow/index'
					})
				});
			},
		}
	}
</script>

<style>
</style>