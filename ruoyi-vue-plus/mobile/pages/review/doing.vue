<template>
	<view>
		<u-search placeholder="输入合同名/合同编号搜索" v-model="searchKey" @search="search" @custom="search" bg-color="white" shape="square" style="margin: 10px 10px"></u-search>
		<view v-if="list.length > 0">
			<block v-for="(item, index) in list" :key="index">
				<view class="workflow_card">
					<view class="card_title">
						<text class="iconfont icon-send title-icon"></text>
						合同名：{{ item.contractName }}
					</view>
					<view class="card_body">
						<u-row justify="space-between">
							<u-col span="3">用印类型：</u-col>
							<u-col span="9">
								<view style="display: flex">
									<u-tag size="mini" shape="circle" v-if="item.applyType == '0'" text="合同复核"></u-tag>
									<u-tag size="mini" shape="circle" v-if="item.applyType == '1'" text="变更复核"></u-tag>
								</view>
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">相对方：</u-col>
							<u-col span="9">
								{{ item.partnerNames }}
							</u-col>
						</u-row>
						<u-row justify="space-between">
							<u-col span="3">合同申请人：</u-col>
							<u-col span="9">
								{{ item.contractChargeName }}
							</u-col>
						</u-row>

						<u-row justify="space-between">
							<u-col span="3">发起时间：</u-col>
							<u-col span="9">
								{{parseTime(item.uploadSealTime, "{y}-{m}-{d}")}}
							</u-col>
						</u-row>
						<view style="display: flex; margin-top: 15px; width: 100%">
							<u-button text="查看合同" v-if="item.applyType == '0'" size="small" @click="showContractDetail(item.contractDraftId)"></u-button>
							<u-button text="查看变更单" v-if="item.applyType == '1'" size="small" @click="showChangeDetail(item.auditId)"></u-button>
							<view style="width: 120px; height: 10px"></view>
							<u-button type="primary" color="rgb(69,160,215)" text="进入复核" @click="showReviewForm(item)" size="small"></u-button>
						</view>
					</view>
				</view>
			</block>
			<u-loadmore :status="status" @loadmore="loadmore" loading-text="数据正在加载中" loadmore-text="点击加载更多" nomore-text="没有更多数据了" />
		</view>
		<u-empty marginTop="150" mode="data" icon="/static/emptyIco/messageEmpty.png" v-if="list.length == 0"></u-empty>
		<u-popup :show="signVisible" mode="bottom" @close="signVisible = false" border-radius="14">
			<div style="padding: 20px">
				<u--form labelPosition="left" labelWidth="80" :model="signForm" ref="uForm">
					<u-form-item label="生效时间" borderBottom>
						{{parseTime(signForm.contractEffectiveTime, "{y}-{m}-{d}")}}
					</u-form-item>
					<u-form-item label="结束时间" borderBottom>
						{{parseTime(signForm.contractEndTime, "{y}-{m}-{d}")}}
					</u-form-item>
					<u-form-item label="复核文件" borderBottom>
						<view>
							<view v-for="(temp, index) in signForm.files" :key="index" style="margin:10px 0;">
								<view @click="preview(temp)">
									文件{{index+1}}: {{ temp.name }}
								</view>
							</view>
						</view>
						
					</u-form-item>
					<u-form-item label="复核结果" prop="result" borderBottom>
						<u-radio-group v-model="signForm.result" placement="row">
							<u-radio :customStyle="{ marginRight: '8px' }" v-for="(item, index) in signRadio" :key="index" :label="item.name" :name="item.name"></u-radio>
						</u-radio-group>
					</u-form-item>
				</u--form>
				<u-button type="primary" :disabled="signForm.isSubmit" color="rgb(69,160,215)" style="margin-top: 40px" @tap="submit">确认</u-button>
			</div>
		</u-popup>
	</view>
</template>

<script>
import { listReview, applyReviewPass, applyReviewRefuse } from '@/api/contract.js';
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
			signVisible: false,
			signForm: {
				isSubmit: false,
				sealSignRefuseReason: undefined,
				id: undefined,
				stampName: '',
				result:undefined,
				contractDraftId: undefined,
			},
			signRadio: [
				{
					name: '通过',
					disabled: false
				},
				{
					name: '不通过',
					disabled: false
				}
			]
		};
	},
	onShow() {
		this.init();
	},
	methods: {
		init() {
			this.list = [];
			this.currentPage = 1;
			this.getList();
		},
		showContractDetail(draftId) {
			uni.navigateTo({
				url: '/pages/contract/contract?id=' + draftId
			});
		},
		showChangeDetail(changeId) {
			uni.navigateTo({
				url: '/pages/contract/changeDetail?id=' + changeId
			});
		},
		showReviewForm(row) {
			this.signVisible = true;
			this.signForm.contractEffectiveTime = row.contractEffectiveTime;
			this.signForm.contractEndTime = row.contractEndTime;
			this.signForm.result = undefined;
			this.signForm.id = row.id;
			this.signForm.contractDraftId = row.contractDraftId;
			this.signForm.files = JSON.parse(row.fileJson);
		},
		preview(file) {
			uni.navigateTo({
				url:'/pages/preview/previewH5?file=' + file.uid+"&contractId="+this.signForm.contractDraftId
			})
		},
		submit() {
			if(!this.signForm.result) {
				this.$util.Tips({
					title: '请选择复核结果'
				});
				return;
			}
			if (this.signForm.result == '通过') {
				this.signForm.isSubmit = true;
				applyReviewPass({ id: this.signForm.id })
					.then((response) => {
						uni.hideLoading();
						this.$util.Tips({
							title: '复核成功'
						});
						this.signForm.isSubmit = false;
						this.signVisible = false;
						let that = this;
						setTimeout(function() {
							that.search();
						}, 2000);
					})
					.catch(() => {
						uni.hideLoading();
						this.signForm.isSubmit = false;
						this.signVisible = false;
					});
			}
			if (this.signForm.result == '不通过') {
				
				this.signForm.isSubmit = true;
				uni.showLoading({
					title: '数据提交中'
				});
				var data = {
					id: this.signForm.id,
				};
				applyReviewRefuse(data)
					.then((response) => {
						uni.hideLoading();
						this.$util.Tips({
							title: '处理成功'
						});
						this.signForm.isSubmit = false;
						this.signVisible = false;
						let that = this;
						setTimeout(function() {
							that.search();
						}, 2000);
					})
					.catch(() => {
						uni.hideLoading();
						this.signForm.isSubmit = false;
						this.signVisible = false;
					});
			}
		},
		getList: function () {
			let that = this;
			uni.showLoading({
				title: '数据加载中'
			});

			listReview({
				pageSize: this.pageSize,
				pageNum: this.currentPage,
				searchKey: this.searchKey
			}).then((res) => {
				//获取新列表
				let arr = res.rows;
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

<style></style>
