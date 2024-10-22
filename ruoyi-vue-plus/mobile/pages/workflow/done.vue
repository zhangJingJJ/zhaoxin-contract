<template>
	<view>
		<u-search placeholder="输入合同名/合同编号搜索" v-model="searchKey" @search="search" @custom="search"  bg-color="white" shape="square"
			style="margin:10px 10px;"></u-search>
		<view v-if="list.length>0">
			<block v-for="(item,index) in list" :key="index">
				<view class="workflow_card" @click="showDetail(item.flowType, item.instanceId, item.taskId, item.contractId)">
					<view class="card_title">
						<text class="iconfont icon-send title-icon"></text>
						合同名：{{ item.instanceTitle }}
					</view>
					<view class="card_body">
						<u-row justify="space-between">
							<u-col span="3">
								流程编号：
							</u-col>
							<u-col span="9">
								{{item.businessNo}}
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">
								当前环节：
							</u-col>
							<u-col span="9">
								{{item.taskName}}
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">
								流程类型：
							</u-col>
							<u-col span="9">
								<view style="display:flex;">
									<u-tag size="mini" shape="circle" v-if="item.flowType == 'audit'" text="合同审批">
									</u-tag>
									<u-tag size="mini" shape="circle" v-if="item.flowType == 'change'" text="变更审批">
									</u-tag>
								</view>
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">
								开始时间：
							</u-col>
							<u-col span="9">
								{{item.startTime}}
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">
								处理时间：
							</u-col>
							<u-col span="9">
								{{item.endTime}}
							</u-col>
						</u-row>
					</view>
				</view>
			</block>
			<u-loadmore :status="status" @loadmore="loadmore" loading-text="数据正在加载中" loadmore-text="点击加载更多"
				nomore-text="没有更多数据了" />
		</view>
		<u-empty marginTop="150" icon="/static/emptyIco/messageEmpty.png" mode="data" v-if="list.length == 0">
		</u-empty>

	</view>
</template>

<script>
	import {
		getDoing,
		getDone
	} from "@/api/workflow.js";
	export default {
		name: "doing",
		data() {
			return {
				searchKey:'',
				list: [],
				page: {},
				pageSize: 5,
				currentPage: 1,
				hasMore: true,
				status: 'loadmore',
			};
		},
		methods: {
			init() {
				this.list = [];
				this.currentPage = 1;
				this.getList();
			},
			showDetail(flowType, instanceId, taskId, contractId){
				if(flowType == 'audit') {
					uni.navigateTo({
						url:'/pages/workflow/auditDetail?instanceId=' + instanceId+"&taskId="+ taskId+"&contractId="+contractId
					})
				} else if(flowType == 'change') {
					uni.navigateTo({
						url:'/pages/workflow/changeDetail?instanceId=' + instanceId+"&taskId="+ taskId+"&contractId="+contractId
					})
				}
			},
			getList: function() {
				let that = this;
				uni.showLoading({
					title: '数据加载中'
				})
				getDone(this.currentPage, this.pageSize, this.searchKey).then(res => {
					//获取新列表
					let arr = res.rows;
					//新列表数据与原列表数据合并
					that.list = that.list.concat(arr);

					if (that.currentPage * that.pageSize >= res
						.total) {
						this.hasMore = false;
						this.status = 'nomore';
					} else {
						this.status = "loadmore";
					}
					uni.hideLoading();
				});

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
	}
</script>

<style>

</style>
