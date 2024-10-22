<template>
	<view class="buttom-box" style="display:block;" v-if="showActions">
		<view>
			<u--textarea v-model="comment" placeholder="请填写审批意见" autoHeight maxlength="100"></u--textarea>
		</view>
		<view class="flow-button" style="justify-content: space-between;padding:10px;box-sizing:border-box">

			<div style="width:90px;">
				<button class="btn-keep btn-same" @tap="showMoreAction" size="mini" :disabled="isBtnClicks"
					style="color:#555;border:0;background-color:white;padding:0 18px;">
					<span class="iconfont icon-unorderedlist" style="margin-right:10px;"></span>更多
				</button>
				<u-action-sheet :show="show" cancelText="取消" :actions="moreActions" title="请选择操作"
					@close="show = false" @select="actionSelected">
				</u-action-sheet>
			</div>
			<div style="width:130px;">
				<button class="btn-keep btn-same" @tap="backTo" :disabled="isBtnClicks" style="color:#f56c6c;">
					<span class="iconfont icon-close" style="margin-right:10px;"></span>驳回
				</button>
			</div>
			<div style="width:130px;">
				<button class="btn-submit btn-same" @tap="agree" :disabled="isBtnClicks" style="color:#3c9cff">
					<span class="iconfont icon-check" style="margin-right:10px;"></span>同意</button>
			</div>
			<!-- <button class="btn-keep btn-same" @tap="showRefuse" :disabled="isBtnClicks" style="color:#f56c6c;">
				<span class="iconfont icon-close" style="margin-right:10px;"></span>拒绝
			</button> -->

			<!-- <button class="btn-transfer btn-same" @tap="transfer" :disabled="isBtnClicks" style="color:#3c9cff">
				<span class="iconfont icon-share" style="margin-right:10px;"></span>转办</button> -->
		</view>
		
		<u-modal :show="refuseShow" title="提示" content="拒绝后,审批流程将终止。" @confirm="refuse()" ref="refuseDialog"
			:showCancelButton="true" @cancel="refuseShow = false" :asyncClose="true"></u-modal>
		<tki-tree ref="tree" :range="userList" :multiple="false" :selectParent="false" rangeKey="name"
			@confirm="changeUser"></tki-tree>
		<backTo ref="backTo" />
		<refuse ref="refuse" />
	</view>
</template>

<script>
	import {
		reject,
		approval,
		userList,
		delegate,
		listHistory,
		getConfig
	} from "@/api/workflow.js";
	import {
		HTTP_REQUEST_URL,
		TOKENNAME,
	} from '@/config/app.js';
	import {
		initsdk
	} from "@/utils/qywx.js";
	import {
		saveAs
	} from 'file-saver'
	import axios from 'axios'
	import {
		blobValidate
	} from '@/utils/validate.js'
	import tkiTree from '@/components/tki-tree/tki-tree.vue'
	import backTo from '@/components/workflow/backTo.vue'
	import refuse from '@/components/workflow/refuse.vue'
	export default {
		data() {
			return {
				showActions: false,
				isBtnClicks: false,
				refuseShow: false,
				userList: [],
				taskList: [],
				show: false,
				taskId: '',
				instanceId: '',
				comment: '',
				moreActions: [{
						name: '转办',
						method: 'transfer',
					},
					{
						name: '拒绝',
						method: 'refuse'
					},
				],
				taskConfig:{},
			}
		},
		components: {
			tkiTree,
			backTo,
			refuse
		},
		methods: {
			async loadConfig(instanceId, taskId){
				//查询任务配置信息
				const {data} =  await getConfig(instanceId, taskId);
				this.taskConfig = data.properties;
			},
			showAction(instanceId, taskId){
				this.instanceId = instanceId;
				this.taskId = taskId;
				//查询可以的转办人
				userList().then(res => {
					this.userList = res.data;
				})
				//查询历史
				listHistory(this.instanceId).then(res => {
					this.taskList = res.rows
				})
				
				this.loadConfig(this.instanceId, this.taskId);
				this.showActions = true;
			},
			actionSelected(data) {
				if (data.method == 'refuse') {
					this.showRefuse();
					this.show = false;
				} else if(data.method == 'transfer') {
					this.transfer();
					this.show = false;
				}
			},
			agree() {
				if (!this.comment) {
					uni.showToast({
						title: '请输入审批意见',
						icon: 'none',
						duration: 2000
					});
				} else {
					this.isBtnClicks = true;
					uni.showLoading({
						title: '提交中'
					});
					approval(this.instanceId, this.taskId, this.comment).then(res => {
						uni.hideLoading();
						this.$util.Tips({
							title: '处理成功',
							icon: 'success'
						}, {
							tab: 3,
							url: '/pages/workflow/index'
						})
					});
				}
			},
			showRefuse() {
				this.$refs.refuse.show(this.instanceId, this.taskId);
			},
			showMoreAction() {
				this.show = true;
			},
			/* 转办 */
			transfer() {
				this.$refs.tree._show();
			},
			/*驳回*/
			backTo() {
				this.$refs.backTo.show(this.instanceId, this.taskId, this.taskConfig);
			},
			changeUser(data) {
				this.isBtnClicks = true;
				uni.showLoading({
					title: '提交中'
				});
				delegate(this.instanceId, this.taskId, data[0].id).then(res => {
					uni.hideLoading();
					this.$util.Tips({
						title: '转办成功',
						icon: 'success'
					}, {
						tab: 3,
						url: '/pages/workflow/index'
					})
				})
			},
		}
	}
</script>

<style lang="scss">
	page {
		background-color: $background-color;
	}

	/* 按钮悬浮底部 */
	.buttom-box {
		width: 100%;
		min-height: 138rpx;
		max-height: 280rpx;
		/* padding: 0 1%; */
		background-color: #f2f2f2;
		display: -webkit-box;
		display: -webkit-flex;
		display: -ms-flexbox;
		display: flex;
		position: fixed;
		z-index: 20;
		bottom: 0;
		-webkit-transition: all .15s linear;
		-o-transition: all .15s linear;
		transition: all .15s linear;
		border-bottom: solid 1rpx #ddd;
		box-shadow: 0 -2px 5px #e1e5ec;
	}

	.flow-button {
		display: flex;
		flex-direction: row;
		width: 100%;
		align-items: center;
		justify-content: center;
		background-color: white;
		padding: 10px 0;
	}

	.versions-special {
		height: 60rpx;
		width: 100%;
		margin-top: 20rpx;
		text-align: center;
		font-size: 24rpx;
		color: #9A9A9A;
		position: fixed;
		bottom: 0;
	}

	.btn-same::after {
		content: none;
	}

	.btn-same {
		padding: 0 20px;
	}
 
	.btn-keep {
		color: #606060;
		/* background: linear-gradient(-90deg, rgba(72, 105, 238, 1), rgba(75, 139, 249, 1)); */
	}
</style>