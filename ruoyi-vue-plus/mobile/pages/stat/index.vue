<template>
	<view>
		<u-search placeholder="输入合同名/合同编号搜索" v-model="searchKey" @search="search" @custom="search" bg-color="white" shape="square" style="margin: 10px 10px"></u-search>
		<view>
			<view style="background-color: white; padding: 10px 10px; margin-bottom: 10px">
				<sort ref="sorts" @filterConfirm="filterConfirm" @changeSort="changeSort"></sort>
			</view>
		</view>
		<view v-if="list.length > 0" style="padding: 0 12px 12px 12px">
			<block v-for="(item, index) in list" :key="index">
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
								<div class="table-cell">申请人：{{ item.auditForm.applyUserName }}</div>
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
			<u-loadmore :status="status" @loadmore="loadmore" loading-text="数据正在加载中" loadmore-text="点击加载更多" nomore-text="没有更多数据了" />
		</view>
		<u-empty marginTop="150" icon="/static/emptyIco/messageEmpty.png" mode="data" v-if="list.length == 0"></u-empty>
	</view>
</template>

<script>
import { listBook } from '@/api/contract.js';
import sort from './sort.vue';
export default {
	name: 'doing',
	data() {
		return {
			list: [],
			searchKey: '',
			page: {},
			pageSize: 5,
			currentPage: 1,
			hasMore: true,
			status: 'loadmore',
			form:{
				createTimeOrder: undefined,
			},
			searchForm:{
				
			},
		};
	},
	components: { sort },
	onShow() {
		this.init();
	},
	methods: {
		init() {
			this.list = [];
			this.currentPage = 1;
			this.getList();
		},
		showDetail(id) {
			uni.navigateTo({
				url: '/pages/contract/contract?id=' + id
			});
		},
		getList: function () {
			let that = this;
			uni.showLoading({
				title: '数据加载中'
			});
			var search = Object.assign({
				pageNum: this.currentPage,
				pageSize: this.pageSize,
				searchKey: this.searchKey
			}, this.searchForm);
			listBook(search).then((res) => {
				//获取新列表
				let arr = res.rows;
				//console.log(arr);
				//新列表数据与原列表数据合并
				that.list = that.list.concat(arr);

				if (that.currentPage * that.pageSize >= res.total) {
					this.hasMore = false;
					this.status = 'nomore';
				} else {
					this.status = 'loadmore';
				}
				uni.hideLoading();
			});
		},
		filterConfirm(form) {
			this.searchForm = Object.assign(this.form, form);
			this.search();
		},
		changeSort(sort) {
			this.searchForm.createTimeOrder = sort;
			this.search();
		},
		search() {
			this.currentPage = 1;
			this.list = [];
			this.getList();
		},
		loadmore() {
			this.currentPage = this.currentPage + 1;
			this.getList();
		}
	}
};
</script>

<style lang="scss">
page {
	background-color: $background-color;
}

::v-deep .u-button--primary,
.u-tag--primary {
	background-color: $button-one !important;
	border-color: $button-one !important;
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
</style>
