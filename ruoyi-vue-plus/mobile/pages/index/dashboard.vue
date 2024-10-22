<template>
	<view class="dashboardPage">
		<!-- <u-alert title="欢迎使用肇新合同管理系统" type="warning"></u-alert> -->
		<view class="bg-top bg-blue">
			<u-grid :border="false" col="4">
				<u-grid-item class="todo" v-for="(item, index) in countList" :key="index" @click="toUrl(item)">
					<view class="num">{{ item.count }}</view>
					<view class="txt">{{ item.title }}</view>
				</u-grid-item>
			</u-grid>
			<view class="top-box">
				<u-grid :border="false" v-if="menus.length" col="4">
					<u-grid-item v-for="(item, index) in menus" :key="index" class="item" @click="toUrl(item)">
						<view class="picture">
							<view :style="{ color: item.color, fontSize: 50 + 'rpx' }" :class="item.icon"></view>
						</view>
						<view class="menu-txt">{{ item.title }}</view>
					</u-grid-item>
				</u-grid>
			</view>
		</view>
		<view style="height: 60px"></view>

		<!--
		<view class="zx-title">最新合同</view>
		<view class="docList" v-if="docList.length > 0" style="padding: 0 12px 12px 12px">

			<block v-for="(item, index) in docList" :key="index">
				<div class="" @click="showDetail(item.id)">
					<div class="ledger_simple_card">
						<div class="subject_c">
							<div class="subject">{{item.contractName}}</div>
							<div class="st_account_c st_01">
								<div class="st">{{item.inouttype}}</div>
								<div class="amount">
									{{item.currency}}:{{moneyFormat(item.amount)}}
									<div class="status_label">{{item.contractStatusName}}</div>
								</div>
								<div class="clear"></div>
							</div>
						</div>
						<div class="table ledger_simple_info" >
							<div class="table-row">
								<div class="table-cell">编号: {{ item.contractCode }}</div>
								<div class="table-cell">申请人：{{ item.applyUserName }}</div>
							</div>
							<div class="table-row">
								<div class="table-cell">负责人： {{ item.contractChargeName }}</div>
								<div class="table-cell">申请时间： {{parseTime(item.contractApproveApplyTime, "{y}-{m}-{d}")}}</div>
							</div>
							<div class="table-row">
								<div class="table-cell">合同类型： {{ item.contractTypeName }}</div>
								<div class="table-cell"></div>
							</div>
						</div>
					</div>
				</div>
			</block>
		</view>
		<view v-if="docList.length == 0" style="background-color: white; height: calc(100vh - 310px); overflow: hidden; margin: 0 12px 12px 12px;border-radius: 10px;">
			<u-empty marginTop="100" icon="/static/emptyIco/messageEmpty.png" ></u-empty>
		</view>
		-->
		<view class="zx-title">
			<view class="text">待我审批</view>
			<view style="width: 90px">
				<u-button @tap="showBatchDialog" plain size="small" class="customeStyle" icon="checkbox-mark" text="批量同意"></u-button>
			</view>
		</view>
		<view v-if="doingList.length > 0">
			<block v-for="(item, index) in doingList" :key="index">
				<view class="workflow_card" @click="showAuditDetail(item.flowType, item.instanceId, item.taskId, item.contractId)">
					<view class="card_title">
						<text class="iconfont icon-send title-icon"></text>
						合同名：{{ item.instanceTitle }}
					</view>
					<view class="card_body">
						<u-row justify="space-between">
							<u-col span="3">流程编号：</u-col>
							<u-col span="9">
								{{ item.businessNo }}
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">当前环节：</u-col>
							<u-col span="9">
								{{ item.taskName }}
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">流程类型：</u-col>
							<u-col span="9">
								<view style="display: flex">
									<u-tag size="mini" shape="circle" v-if="item.flowType == 'audit'" text="合同审批"></u-tag>
									<u-tag size="mini" shape="circle" v-if="item.flowType == 'change'" text="变更审批"></u-tag>
								</view>
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">开始时间：</u-col>
							<u-col span="9">
								{{ item.createTime }}
							</u-col>
						</u-row>
					</view>
				</view>
			</block>
			<u-loadmore :status="status" @loadmore="loadmore" loading-text="数据正在加载中" loadmore-text="点击加载更多" nomore-text="没有更多数据了" />
		</view>
		<view v-if="doingList.length == 0" style="background-color: white; height: calc(100vh - 310px); overflow: hidden; margin: 0 12px 12px 12px; border-radius: 10px">
			<u-empty marginTop="100" icon="/static/emptyIco/messageEmpty.png"></u-empty>
		</view>
		<u-modal :show="showBatch" title="批量审批通过" @cancel="showBatch = false" @confirm="batchComplete" showCancelButton :content='batchContent'></u-modal>
	</view>
</template>

<script>
import { HTTP_REQUEST_URL } from '@/config/app.js';
import { listBook, dashboard, listSeal, listReview } from '@/api/contract.js';
import { getDoing, batchApproval } from '@/api/workflow.js';

export default {
	data() {
		return {
			tips: true,
			src: '/static/background.png',
			menus: [
				{
					icon: 'iconfont icon-file-word-fill',
					color: '#FE5155',
					title: '合同审批',
					url: '/pages/workflow/index'
				},
				{
					icon: 'iconfont icon-audit',
					color: '#FE5155',
					title: '合同用印',
					url: '/pages/seal/index'
				},
				{
					icon: 'iconfont icon-file-pdf-fill',
					color: '#FE5155',
					title: '合同复核',
					url: '/pages/review/index'
				},
				{
					icon: 'iconfont icon-Report',
					color: '#FE5155',
					title: '合同台账',
					url: '/pages/stat/index'
				}
			],
			countList: [
				{
					title: '审核中',
					count: '',
					show: false,
					url: '/pages/stat/index'
				},
				{
					title: '待我审核',
					count: ' ',
					show: false,
					url: '/pages/workflow/index'
				},
				{
					title: '待我盖章',
					count: '',
					show: false,
					url: '/pages/seal/index'
				},
				{
					title: '待我复核',
					count: '',
					show: false,
					url: '/pages/review/index'
				}
			],
			docList: [],
			doingList: [],
			page: {},
			pageSize: 10,
			currentPage: 1,
			hasMore: true,
			status: 'loadmore',
			baseUrl: HTTP_REQUEST_URL,
			sealP: false,
			reviewP: false,
			showBatch: false,
			batchContent:'',
		};
	},
	onLoad(options) {},
	onShow() {
		this.getDashboard();
		this.getContract();
		this.doingList = [];
		this.currentPage = 1;
		this.getDoingContract();
	},
	methods: {
		toUrl(data) {
			if (data.url == '/pages/review/index' && !this.reviewP) {
				this.$util.Tips({
					title: '您没有复核的权限'
				});
				return;
			}
			if (data.url == '/pages/seal/index' && !this.sealP) {
				this.$util.Tips({
					title: '您没有盖章的权限'
				});
				return;
			}
			uni.navigateTo({
				url: data.url
			});
		},
		showBatchDialog() {
			if(this.doingList.length == 0){
				//提示没有要审核的合同
				this.$util.Tips({
					title: '没有待审批的合同'
				});
			} else {
				this.showBatch = true;
				this.batchContent = "您当前选择了“" + this.doingList.length + "”份合同,点击“确认”按钮后，选择的合同将会批量审批通过，请确保您已经仔细审查了所有合同内容”。" ;
			}
		},
		batchComplete() {
			let that = this;
			batchApproval(this.doingList, this.comment).then(res => {
				uni.hideLoading();
				this.$util.Tips({
					title: '处理成功',
					icon: 'success'
				})
				this.showBatch = false;
				this.currentPage = 1;
				this.pageSize = 10;
				//延迟2秒后加载
				setTimeout(function() {
					that.doingList = [];
					this.getDoingContract();
				}, 2000);
				
			});
		},
		getDashboard() {
			uni.showLoading({
				title: '加载中'
			});
			dashboard().then(async (res) => {
				this.sealP = res.data.sealP;
				this.reviewP = res.data.reviewP;
				var count = [];
				if (res.data.sealP == true) {
					var data = await listSeal({
						pageSize: 1,
						pageNum: 1,
						searchKey: ''
					});

					count[2] = data.total;
				} else {
					count[2] = 0;
				}
				if (res.data.reviewP == true) {
					var data = await listReview({
						pageSize: 1,
						pageNum: 1,
						searchKey: ''
					});
					count[3] = data.total;
				} else {
					count[3] = 0;
				}
				count[0] = res.data.auditCount;
				var data = await getDoing(1, 1, '');
				count[1] = data.total;

				for (var i = 0; i < count.length; i++) {
					this.countList[i].count = count[i];
				}
				uni.hideLoading();
			});
		},
		getContract() {
			// uni.showLoading({
			// 	title: '加载中'
			// });
			var search = {
				pageSize: 5,
				pageNum: 1,
				createTimeOrder: 'ascending'
			};
			listBook(search).then((res) => {
				//获取新列表
				let arr = res.rows;
				//this.docList = arr;
				//uni.hideLoading();
			});
		},
		getDoingContract() {
			let that = this;
			uni.showLoading({
				title: '数据加载中'
			});

			getDoing(this.currentPage, this.pageSize, '').then((res) => {
				//获取新列表
				let arr = res.rows;
				//新列表数据与原列表数据合并
				that.doingList = that.doingList.concat(arr);

				if (that.currentPage * that.pageSize >= res.total) {
					this.hasMore = false;
					this.status = 'nomore';
				} else {
					this.status = 'loadmore';
				}
				uni.hideLoading();
			});
		},
		loadmore() {
			this.currentPage = this.currentPage + 1;
			this.getDoingContract();
		},
		showDetail(id) {
			uni.navigateTo({
				url: '/pages/contract/contract?id=' + id
			});
		},
		showAuditDetail(flowType, id, taskId, contractId) {
			if (flowType == 'audit') {
				uni.navigateTo({
					url: '/pages/workflow/auditDetail?instanceId=' + id + '&taskId=' + taskId+"&contractId="+contractId
				});
			} else if (flowType == 'change') {
				uni.navigateTo({
					url: '/pages/workflow/changeDetail?instanceId=' + id + '&taskId=' + taskId+"&contractId="+contractId
				});
			}
		}
	}
};
</script>

<style lang="scss">
.dashboardPage {
	background-color: rgb(246, 246, 246);
	min-height: 100vh;
}
.zx-title {
	margin-top: 20rpx;
	margin-bottom: 20rpx;
	margin-left: 32rpx;
	margin-right: 32rpx;
	height: 44rpx;
	font-size: 36rpx;
	font-weight: 500;
	line-height: 44rpx;
	color: rgb(51, 51, 51);
	display: flex; /* 使用Flexbox布局 */
	align-items: center; /* 垂直居中 */
	justify-content: space-between; /* 两端对齐 */

	.text {
		flex: 1; /* 文字占据剩余空间 */
	}
}

.gap {
	background-color: $background-color;
	height: 20rpx;
}

.item {
	padding: 0rpx 16rpx 30rpx 16rpx;

	.picture {
		text-align: center;
		background-color: #fef2f2;
		border-radius: 50%;
		width: 96rpx;
		height: 96rpx;
		line-height: 96rpx;
	}

	.menu-txt {
		margin-top: 16rpx;
		color: #646566;
		font-size: 24rpx;
	}
}

.todo {
	font-family: 'PingFang SC', Avenir, Helvetica, Arial, sans-serif;
	margin: 10px 0;
	.num {
		font-size: 22px;
		height: 25px;
	}
	.txt {
		font-size: 14px;
		color: #fff;
	}
}

.bg-top {
	height: 160px;
	padding-top: 30px;
	border-radius: 0 0 5% 5%;

	.top-box {
		top: 30px;
		margin: 10px;
		background-color: #ffffff;
		border-radius: 20rpx;
		padding: 15px 0 0;
		position: relative;
	}
}
.bg-blue {
	//background-color: #0081ff;
	//background-color: rgb(58, 117, 197);
	background-image: url('/static/background.png');
	background-size: cover;
	color: #ffffff;
}

::v-deep .workflow_card {
	background-color: white;
	margin-bottom: 20rpx;
	padding: 0 10px;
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

::v-deep .customeStyle {
	border-color: #f58f8f !important;
	color: #f58f8f !important;
	.u-icon__icon--info {
		color: #f58f8f !important;
	}
}
</style>
