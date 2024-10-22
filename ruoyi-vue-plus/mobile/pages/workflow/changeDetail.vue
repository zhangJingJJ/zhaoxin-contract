<template>
	<view class="container">
		<u-sticky style="background-color:white;" offset-top="0" customNavHeight="0">
			<u-tabs @click="clickTab" :list="tabs" lineWidth="40" lineHeight="3" :scrollable="false" lineColor="#ee0a24"
				:activeStyle="{
			            color: '#303133',
			            transform: 'scale(1.05)',
			        }" :inactiveStyle="{
			            color: '#606266',
			            transform: 'scale(1)'
			        }"></u-tabs>
		</u-sticky>

		<view class="work_detail">
			<view v-if="tabSelected == '审批信息'">
				<view class="group_title">基本信息</view>
				<u-cell-group>
					<u-cell title="变更单号" :value="detail.form.changeCode"></u-cell>
					<u-cell title="合同类型" :value="detail.form.form.name"></u-cell>
					<u-cell title="合同名" :value="detail.form.contractName"></u-cell>
					<u-cell title="合同编号" :value="detail.form.contractCode"></u-cell>
					<u-cell title="变更类型" :value="detail.form.changeType">
						<text slot="value" class="slot-value">
							<span v-if="detail.form.changeType == '1'">合同变更</span>
							<span v-if="detail.form.changeType == '2'">合同中止</span>
							<span v-if="detail.form.changeType == '3'">合同终止</span>
							<span v-if="detail.form.changeType == '4'">合同解除</span>
						</text>
					</u-cell>
					<u-cell title="印章类型" :value="detail.form.stampType">
						<text slot="value" class="slot-value">{{detail.formMobile.stampType}}</text>
					</u-cell>
					<u-cell title="文件是否已签署" :value="detail.form.stampFlag">
						<text slot="value" class="slot-value">
							<view v-if="detail.form.stampFlag == '0'">
								否
							</view>
							<view v-if="detail.form.stampFlag == '1'">
								是
							</view>
						</text>
					</u-cell>
					<u-cell title="变更事由" :value="detail.form.changeReason">
						<text slot="value" class="slot-value">{{detail.form.changeReason}}</text>
					</u-cell>
				</u-cell-group>	
				<view class="group_title">变更后文件</view>
				<u-cell-group>
					<block v-for="(item, index) in files" :key="index">
						<u-cell :title="`${item.name}`" @click="preview(item)">
							<u-icon slot="icon" name="file-text" color="#2979ff" size="28"
								customStyle="margin: -3px 5px -3px 0"></u-icon>
				
						</u-cell>
					</block>
				</u-cell-group>
				<view class="group_title">变更后信息</view>
				<u-cell-group>
					<u-cell title="合同金额(含税)" :value="detail.form.amount">
						<text slot="value" class="slot-value">{{moneyFormat(detail.form.amount)}}</text>
					</u-cell>
					<u-cell title="币种" :value="detail.formMobile.currency">
					</u-cell>
					<u-cell title="合同截止时间" :value="detail.form.endTime">
						<text slot="value" class="slot-value">{{parseTime(detail.form.endTime, "{y}-{m}-{d}")}}</text>
					</u-cell>
					<u-cell title="开票类型" :value="detail.formMobile.invoiceType">
						<text slot="value" class="slot-value">{{detail.formMobile.invoiceType}}</text>
					</u-cell>
					<u-cell title="税率" :value="detail.form.tax">
						<text slot="value" class="slot-value">{{moneyFormat(detail.form.tax)}}%</text>
					</u-cell>
					<u-cell title="合同金额(未税)" :value="detail.form.excludeTaxAmount">
						<text slot="value" class="slot-value">{{moneyFormat(detail.form.excludeTaxAmount)}}</text>
					</u-cell>
					<block v-for="(item, index) in extLabel" :key="index">
						<u-cell :title="`${item.name}`" :value="extValue[item.keyId]">
						</u-cell>
					</block>
				</u-cell-group>
				<view class="group_title">发起人信息</view>
				<u-cell-group style="margin-bottom:100px;">
					<u-cell title="流程发起人" :value="detail.form.applyUserName">
					</u-cell>
					<u-cell title="流程发起部门" :value="detail.form.applyDeptName">
					</u-cell>
				</u-cell-group>
			</view>
			<view v-if="tabSelected == '原合同信息'">
				<view class="group_title">合同基本信息</view>
				<u-cell-group>
					<u-cell title="合同类型" :value="detail.form.form.name"></u-cell>
					<u-cell title="合同名" :value="detail.his.contractName"></u-cell>
					<u-cell title="合同编号" :value="detail.his.contractCode"></u-cell>
					<u-cell title="签约主体" :value="detail.his.subjectNames">
						<text slot="value" class="slot-value">{{detail.his.subjectNames}}</text>
					</u-cell>
					<u-cell title="相对方" :value="detail.his.partnerNames">
						<text slot="value" class="slot-value">{{detail.his.partnerNames}}</text>
					</u-cell>
					<u-cell title="收支类型" :value="detail.his.inouttype">
						<text slot="value" class="slot-value">{{detail.his.inouttype}}</text>
					</u-cell>
					<u-cell title="合同金额(含税)" :value="detail.his.amount">
						<text slot="value" class="slot-value">{{moneyFormat(detail.his.amount)}}</text>
					</u-cell>
					<u-cell title="币种" :value="detail.his.currency">
					</u-cell>
					<u-cell title="合同开始时间" :value="detail.his.effectiveTime">
						<text slot="value"
							class="slot-value">{{parseTime(detail.his.effectiveTime, "{y}-{m}-{d}")}}</text>
					</u-cell>
					<u-cell title="合同截止时间" :value="detail.his.endTime">
						<text slot="value" class="slot-value">{{parseTime(detail.his.endTime, "{y}-{m}-{d}")}}</text>
					</u-cell>
					<u-cell title="开票类型" :value="detail.his.invoiceType">
						<text slot="value" class="slot-value">{{detail.his.invoiceType}}</text>
					</u-cell>
					<u-cell title="税率" :value="detail.his.tax">
						<text slot="value" class="slot-value">{{moneyFormat(detail.his.tax)}}%</text>
					</u-cell>
					<u-cell title="合同金额(未税)" :value="detail.his.excludeTaxAmount">
						<text slot="value" class="slot-value">{{moneyFormat(detail.his.excludeTaxAmount)}}</text>
					</u-cell>
					
					<!-- <u-cell title="所属项目">
						<text slot="value"
							class="slot-value">{{detail.his.projectName}}</text>
					</u-cell>
					<u-cell title="项目编号">
						<text slot="value"
							class="slot-value">{{detail.his.projectCode}}</text>
					</u-cell>
					<u-cell title="项目经理">
						<text slot="value"
							class="slot-value">{{detail.his.projectManager}}</text>
					</u-cell> -->
					<u-cell title="合同摘要" :value="detail.his.remarks">
						<text slot="value" class="slot-value">{{detail.his.remarks}}</text>
					</u-cell>
					<!-- <u-cell title="是否为公司模板">
						<text slot="value"
							class="slot-value">{{detail.his.isTemplate}}</text>
					</u-cell>
					<u-cell title="账期">
						<text slot="value"
							class="slot-value">{{detail.his.moneyPeriod}}</text>
					</u-cell> -->
				<!-- 	<u-cell title="资质信息">
						<text slot="value"
							class="slot-value">{{detail.his.certificateType}}</text>
					</u-cell>
					<u-cell title="是否自动续签">
						<text slot="value"
							class="slot-value">{{detail.his.renewal}}</text>
					</u-cell>
					<u-cell title="续签条款">
						<text slot="value"
							class="slot-value">{{detail.his.renewalText}}</text>
					</u-cell> -->
				</u-cell-group>
				<view class="group_title" v-if="hasExt">合同扩展信息</view>
				<u-cell-group>
					<block v-for="(item, index) in extLabel" :key="index">
						<u-cell :title="`${item.name}`" :value="hisExtValue[item.keyId]">
						</u-cell>
					</block>
				</u-cell-group>
				<view class="group_title">合同文件</view>
				<u-cell-group style="padding-bottom:100px;">
					<block v-for="(item, index) in hisFiles" :key="index">
						<u-cell :title="`${item.name}`" @click="preview(item)">
							<u-icon slot="icon" name="file-text" color="#2979ff" size="28"
								customStyle="margin: -3px 5px -3px 0"></u-icon>

						</u-cell>
					</block>
				</u-cell-group>
			</view>
			<view v-if="tabSelected=='流转信息'" style="padding-bottom:40px;">
				<view class="group_title">流转信息</view>
				<view class="timeline">
					<view class="uni-timeline-item" v-for="(item,index) in taskList" :key="item.taskId">
						<view class="uni-timeline-item-divider"></view>
						<view class="uni-timeline-item-content">
							<view class="color-3A3A3A">审核人员：{{item.userName}}</view>
							<view class="datetime">审核时间：{{item.time}}</view>
							<view class="color-9A9A9A">审核节点：{{item.taskName}}</view>

							<view class="color-9A9A9A timeline-handleOpinion">
								审核意见：{{item.fullMsg}}</view>
						</view>
					</view>
				</view>
			</view>
			<actionButton ref="actionButton" />
		</view>
	</view>
</template>

<script>
	import {
		getChangeInfo,
		getFileSize,
		reject,
		approval,
		userList,
		delegate,
		listHistory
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
	import actionButton from '@/components/workflow/action.vue'
	export default {
		data() {
			return {
				taskId: '',
				instanceId: '',
				comment: '',
				tabs: [{
					name: '审批信息',
				},{
					name: '原合同信息',
				}, {
					name: '流转信息',
				}],
				tabSelected: '审批信息',
				detail: {
					dynamicForm: {},
					form: {
						form:{}
					},
					draft: {},
					formMobile: {},
					his:{},
					hisFiles:{}
				},
				urls: [],
				index: 0,
				isStatus: true,
				isBtnClicks: false,
				extLabel: [],
				extValue: [],
				hisExtValue: [],
				hisFiles: [],
				files: [],
				contractFiles: [],
				taskList: [],
				hasExt: false,
			}
		},
		components:{actionButton},
		onLoad: function(options) {
			this.instanceId = options.instanceId;
			this.taskId = options.taskId;
			let that = this;
			//禁用按钮
			if (options.isStatus == 'false') {
				this.isStatus = false;
			} else {
				this.isStatus = true;
			}
			getChangeInfo(options.instanceId)
				.then((res) => {
					that.detail = res.data
					that.files = JSON.parse(res.data.form.uploadFile);
					//解析动态表
					that.extValue = JSON.parse(res.data.form.extData);
					that.extLabel = res.data.form.form.fields;
					that.hisExtValue = JSON.parse(res.data.his.extData);
					that.hisFiles = JSON.parse(res.data.hisFiles.fileGroupsJson);
					
					// 解析是否显示扩展字段
					if (
					  that.extValue &&
					  Object.keys(that.extValue).length > 0
					) {
					  this.hasExt = true;
					}
				});
			//查询历史
			listHistory(options.instanceId).then( res => {
				this.taskList = res.rows
			})
			initsdk(this.$wx);
			
		},
		mounted: function(){
			if(this.isStatus) {
				this.$refs.actionButton.showAction(this.instanceId, this.taskId);
			}
		},
		methods: {
			sectionChange(index) {
				this.index = index;
			},
			clickTab(item) {
				this.tabSelected = item.name;
			},

			preview(file) {
				uni.navigateTo({
					url:'/pages/preview/previewH5?file=' + file.uid+"&contractId="+this.detail.form.contractId
				})
				
				// let filename = file.name;

				// //文件下载，企业微信里不能用
				// // let header = {
				// // 	'Content-Type': 'application/x-www-form-urlencoded'
				// // };
				// // header[TOKENNAME] = 'Bearer ' + this.$store.state.app.token;
				// // axios.get(HTTP_REQUEST_URL + '/conf/file/download/' + file.uid, {
				// // 	headers: header,
				// // 	responseType: 'blob',
				// // }).then(async (response) => {
				// // 	const isLogin = await blobValidate(response.data);
				// // 	if (isLogin) {
				// // 		saveAs(new Blob([response.data], {
				// // 			type: 'application/octet-stream'
				// // 		}), filename)
				// // 	} else {
				// // 		//下载失败
				// // 	}

				// // })
				// getFileSize(file.uid).then(res => {
				// 	let url = HTTP_REQUEST_URL + '/conf/file/qywx/download/' + file.uid+"?token="+res.data.token;
				// 	this.$wx.invoke(
				// 		"previewFile", {
				// 			url: url, // 需要预览文件的地址(必填，可以使用相对路径)
				// 			name: file.name, // 需要预览文件的文件名(不填的话取url的最后部分) 
				// 			size: res.data.size // 需要预览文件的字节大小(必填)
				// 		}
				// 	);
				// })

			}
		}
	}
</script>

<style lang="scss">
	page {
		background-color: $background-color;
	}

	.container {
		padding-bottom: 140rpx;
	}

	.group_title {
		color: $u-tips-color;
		background-color: $background-color;
		padding: 15px;
		font-size: 15px;
	}

	.progress {
		padding-bottom: 20rpx;
		padding-top: 20rpx;
		background-color: white;
	}

	.slot-value {
		max-width: 60vw;
	}

	.work_detail {
		background-color: white;
	}

	/* timeline */
	.timeline {
		padding: 15px;
	}

	.uni-timeline {
		padding: 28rpx;
		display: flex;
		flex-direction: column;
		position: relative;
		background-color: #FFFFFF;
	}

	.uni-timeline-item {
		display: flex;
		flex-direction: row;
		position: relative;
		padding-bottom: 20rpx;
		box-sizing: border-box;
		overflow: hidden;
		background-color: #FFFFFF;
	}

	.uni-timeline-item .uni-timeline-item-keynode {
		width: 179rpx;
		flex-shrink: 0;
		box-sizing: border-box;
		padding-right: 20rpx;
		text-align: right;
		line-height: 65rpx;
	}

	.uni-timeline-item .uni-timeline-item-divider {
		flex-shrink: 0;
		position: relative;
		width: 18rpx;
		height: 18rpx;
		top: 15rpx;
		border-radius: 50%;
		background-color: #CACBCB;
		border: 4rpx solid #EEEEEE;
	}

	.uni-timeline-item-divider::before,
	.uni-timeline-item-divider::after {
		position: absolute;
		left: 8rpx;
		width: 1rpx;
		height: 100vh;
		content: '';
		background: #CACBCB;

	}

	.uni-timeline-item-divider::before {
		bottom: 100%;
	}

	.uni-timeline-item-divider::after {
		top: 100%;
	}


	.uni-timeline-last-item .uni-timeline-item-divider:after {
		display: none;
	}

	.uni-timeline-first-item .uni-timeline-item-divider:before {
		display: none;
	}

	.uni-timeline-item .uni-timeline-item-content {
		padding: 0 20rpx;
	}

	.uni-timeline-last-item .bottom-border::after {
		display: none;
	}

	.uni-timeline-item-content .datetime {
		color: #9A9A9A;
	}

	.timeline-handleOpinion {
		word-break: break-all;
		word-break: break-world;
	}

	/* 自定义节点颜色 */
	.uni-timeline-last-item .uni-timeline-item-divider {
		background: linear-gradient(-90deg, rgba(72, 105, 238, 1), rgba(75, 139, 249, 1));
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
