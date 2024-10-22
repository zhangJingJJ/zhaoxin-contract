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
			
			<view style="background-color: #f1f1f1;overflow:auto;">
				<div class="head_info_c">
					<div class="contract-status" v-bind:class="[statusColor]">
						<i class="mui mui-stamp">
							<svg t="1709109531633" class="stampIcon" viewBox="0 0 1038 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="5327" width="66" height="66"><path d="M1022.3616 384.629029c32.241371 125.249829 17.422629 262.641371-52.238629 383.370971C875.285943 932.381257 703.3856 1024 526.087314 1024c-89.453714 0-177.824914-23.171657-255.414857-68.447086a511.634286 511.634286 0 0 1-102.546286-77.765485l25.658515-14.789486a486.619429 486.619429 0 0 0 91.969828 68.842057c231.716571 134.202514 528.091429 54.432914 662.264686-176.771657a488.667429 488.667429 0 0 0 61.44-183.252114c7.343543-59.245714 3.598629-118.081829-9.976686-174.006858zM527.169829 0a512.351086 512.351086 0 0 1 255.414857 68.447086 515.949714 515.949714 0 0 1 77.6192 55.061943l-24.239543 13.984914a485.083429 485.083429 0 0 0-64.687543-44.792686c-231.716571-134.202514-528.091429-54.974171-662.279314 176.771657A482.523429 482.523429 0 0 0 50.219886 591.140571L23.552 606.544457C1.653029 490.408229 19.543771 366.197029 83.134171 256 177.9712 91.618743 349.871543 0 527.169829 0z"  p-id="5328"></path><path d="M981.152914 408.400457c27.735771 111.762286 13.750857 233.969371-48.7424 341.445486C847.199086 897.536 692.150857 980.114286 532.860343 980.114286a455.826286 455.826286 0 0 1-229.668572-61.937372 459.8784 459.8784 0 0 1-89.117257-66.911085l9.888915-5.705143a452.5056 452.5056 0 0 0 427.446857 109.143771c237.392457-63.151543 379.626057-304.347429 322.208914-541.959314zM534.440229 58.514286a455.826286 455.826286 0 0 1 229.668571 61.937371 464.925257 464.925257 0 0 1 47.338057 31.217372l-7.797028 4.490971a451.247543 451.247543 0 0 0-385.097143-73.8304C199.328914 141.136457 60.8256 351.275886 86.484114 570.221714l-9.801143 5.661257a459.498057 459.498057 0 0 1 58.221715-287.085714C220.086857 141.092571 375.135086 58.514286 534.4256 58.514286z"  p-id="5329"></path><path d="M440.568686 151.888457l26.697143-2.311314-13.355886-22.6304 6.992457-26.0096-26.258286 6.919314-22.528-13.458286-2.852571 26.506972-20.48 17.700571 24.722286 9.728 9.8304 24.3712 17.232457-20.845714v0.029257z m-166.107429 111.703772l8.235886-25.980343 23.683657-13.385143-21.430857-15.36-4.037486-26.653257-21.679543 16.427885-26.302171-3.759542 8.060343 25.234285-11.819886 24.532115 26.331429-0.629029 18.958628 19.573029z m319.575772-111.835429l24.663771 10.898286 0.1024-26.185143 19.075657-18.505143-26.097371-7.3728L599.157029 87.771429l-16.018286 20.874971-26.8288 4.7104 16.427886 20.626286-3.7888 25.994971 25.088-8.221257zM176.9472 423.716571l-0.263314-27.662628 18.373485-19.529143-25.234285-8.791771-11.805257-24.210286-15.36 21.884343L117.028571 370.190629l15.652572 22.045257-3.876572 27.179885 24.868572-8.923428c-0.541257 0.906971 23.303314 13.253486 23.303314 13.253486l-0.029257-0.029258z m713.684114 162.186972l0.555886 27.209143-18.110171 19.061028 24.795428 8.4992 12.288 24.502857 15.36-21.898971L950.857143 638.946743l-15.652572-22.016 3.876572-27.179886-24.605257 8.469943-23.844572-12.317257zM646.568229 855.7568l-26.697143 2.311314 13.399771 22.6304-6.729143 25.556115 25.965715-6.465829 22.528 13.472914 2.837942-26.5216 20.509258-17.700571-24.254172-9.464686-9.8304-24.3712-17.729828 20.5824V855.771429z m-211.704686 4.447086l-1.813943 25.848685-20.48 17.700572 25.263543 8.777143 10.8544 23.698285 17.422628-20.055771 26.975086-2.779429-15.140571-21.752685 5.983085-25.380572-26.7264 6.670629c1.2288 0.073143-22.337829-12.726857-22.337828-12.726857zM801.645714 735.904914l-7.957943 25.468343-23.405714 12.917029 20.962743 15.082057 4.022857 26.697143 21.182172-16.705829 26.331428 3.730286-8.045714-25.205029 11.790628-24.546743-26.331428 0.6144-18.549029-18.051657zM814.855314 578.56c-44.032 166.677943-214.805943 265.742629-380.781714 221.476571a329.8304 329.8304 0 0 1-80.164571-33.3824l-7.650743 4.798172c150.6304 93.096229 347.3408 45.845943 439.998171-105.077029a323.876571 323.876571 0 0 0 47.425829-178.878171l-8.133486 4.534857c0.131657 29.549714-3.028114 58.411886-10.678857 86.528zM477.037714 215.332571c58.338743-7.445943 118.140343 3.744914 170.583772 30.954058l8.850285-4.725029c-142.467657-78.555429-321.316571-27.106743-399.886628 115.360914-23.727543 42.130286-36.1472 90.199771-37.156572 138.737372l8.879543-4.7104c3.642514-140.302629 109.275429-257.3312 248.7296-275.616915z"  p-id="5330"></path></svg>
						</i> 
						<span class="txt">  
							{{statusText}}
						</span>
					</div>
					<div class="subject_c">
						<div class="subject">{{detail.draft.contractName}}</div>
						<div class="st_account_c st_01">
							<div class="st">
								{{detail.draft.inouttype}}
							</div>
								<div class="amount">{{detail.draft.currency}}:{{moneyFormat(detail.draft.amount)}}</div>
							<div class="clear"></div>
						</div>
					</div>
					<div class="table head_info">
						<div class="table-row">
							<div class="table-cell left_hint">合同编号</div>
							<div class="table-cell right_c">
								{{detail.draft.contractCode}}
							</div>
						</div>
						<div class="table-row">
							<div class="table-cell left_hint">币种</div>
							<div class="table-cell right_c">
								{{detail.form.currency}}
							</div>
						</div>
						<div class="table-row">
							<div class="table-cell left_hint">我方主体</div>
							<div class="table-cell right_c">
								{{detail.draft.subjectNames}}
							</div>
						</div>
						<div class="table-row other_row">
							<div class="table-cell left_hint">生效时间</div>
							<div class="table-cell right_c">{{parseTime(detail.draft.effectiveTime, "{y}-{m}-{d}")}}</div>
						</div>
						<div class="table-row other_row">
							<div class="table-cell left_hint">截止时间</div>
							<div class="table-cell right_c">{{parseTime(detail.draft.endTime, "{y}-{m}-{d}")}}</div>
						</div>
						<div class="table-row other_row">
							<div class="table-cell left_hint">合同负责人</div>
							<div class="table-cell right_c">
								{{detail.chargeUser.nickName}}
							</div>
						</div>
					</div>
					<div class="fold_btn_c">
						<i class="fold_btn"></i>
					</div>
				</div>
			</view>
			<view v-if="tabSelected == '合同信息'">
				<view class="group_title">合同基本信息</view>
				<u-cell-group>
					<u-cell title="合同类型" :value="detail.dynamicForm.name"></u-cell>
					<u-cell title="合同名" :value="detail.draft.contractName"></u-cell>
					<u-cell title="合同编号" :value="detail.draft.contractCode"></u-cell>
					<u-cell title="签约主体" :value="detail.draft.subjectNames">
						<text slot="value" class="slot-value">{{detail.draft.subjectNames}}</text>
					</u-cell>
					<u-cell title="相对方" :value="detail.draft.partnerNames">
						<text slot="value" class="slot-value">{{detail.draft.partnerNames}}</text>
					</u-cell>
					<u-cell title="收支类型" :value="detail.draft.inouttype">
						<text slot="value" class="slot-value">{{detail.draft.inouttype}}</text>
					</u-cell>
					<u-cell title="合同金额(含税)" :value="detail.draft.amount">
						<text slot="value" class="slot-value">{{moneyFormat(detail.draft.amount)}}</text>
					</u-cell>
					<u-cell title="币种" :value="detail.draft.currency">
					</u-cell>
					<u-cell title="合同开始时间" :value="detail.draft.effectiveTime">
						<text slot="value"
							class="slot-value">{{parseTime(detail.draft.effectiveTime, "{y}-{m}-{d}")}}</text>
					</u-cell>
					<u-cell title="合同截止时间" :value="detail.draft.endTime">
						<text slot="value" class="slot-value">{{parseTime(detail.draft.endTime, "{y}-{m}-{d}")}}</text>
					</u-cell>
					<u-cell title="开票类型" :value="detail.draft.invoiceType">
						<text slot="value" class="slot-value">{{detail.draft.invoiceType}}</text>
					</u-cell>
					<u-cell title="税率" :value="detail.draft.tax">
						<text slot="value" class="slot-value">{{moneyFormat(detail.draft.tax)}}%</text>
					</u-cell>
					<u-cell title="合同金额(未税)" :value="detail.draft.excludeTaxAmount">
						<text slot="value" class="slot-value">{{moneyFormat(detail.draft.excludeTaxAmount)}}</text>
					</u-cell>
					<u-cell title="印章类型" :value="detail.draft.stampType">
						<text slot="value" class="slot-value">{{detail.form.stampType}}</text>
					</u-cell>
					<!-- <u-cell title="盖章类型" :value="detail.draft.stampOrder">
						<text slot="value" class="slot-value">{{detail.form.stampOrder}}</text>
					</u-cell>
					<u-cell title="所属项目">
						<text slot="value" class="slot-value">{{detail.draft.projectName}}</text>
					</u-cell>
					<u-cell title="项目编号">
						<text slot="value" class="slot-value">{{detail.draft.projectCode}}</text>
					</u-cell>
					<u-cell title="项目经理">
						<text slot="value" class="slot-value">{{detail.draft.projectManager}}</text>
					</u-cell> -->
					<u-cell title="合同摘要" :value="detail.draft.remarks">
						<text slot="value" class="slot-value">{{detail.draft.remarks}}</text>
					</u-cell>
					<!-- <u-cell title="是否为公司模板">
						<text slot="value" class="slot-value">{{detail.draft.isTemplate}}</text>
					</u-cell>
					<u-cell title="账期">
						<text slot="value" class="slot-value">{{detail.draft.moneyPeriod}}</text>
					</u-cell> -->
					<!-- <u-cell title="资质信息">
						<text slot="value"
							class="slot-value">{{detail.form.certificateType}}</text>
					</u-cell>
					<u-cell title="是否自动续签">
						<text slot="value"
							class="slot-value">{{detail.form.renewal}}</text>
					</u-cell>
					<u-cell title="续签条款">
						<text slot="value"
							class="slot-value">{{detail.form.renewalText}}</text>
					</u-cell> -->
				</u-cell-group>
				<view class="group_title" v-if="hasExt">合同扩展信息</view>
				<u-cell-group>
					<block v-for="(item, index) in extLabel" :key="index">
						<u-cell :title="`${item.name}`" :value="extValue[item.keyId]">
						</u-cell>
					</block>
				</u-cell-group>
				<view class="group_title">合同文件</view>
				<u-cell-group>
					<block v-for="(item, index) in files" :key="index">
						<u-cell :title="`${item.name}`" @click="preview(item)">
							<u-icon slot="icon" name="file-text" color="#2979ff" size="28"
								customStyle="margin: -3px 5px -3px 0"></u-icon>
						</u-cell>
					</block>
				</u-cell-group>
				<!-- <view class="group_title">审批附件</view>
				<u-cell-group>
					<block v-for="(item, index) in uploadFiles" :key="index">
						<u-cell :title="`${item.name}`" @click="preview(item)">
							<u-icon slot="icon" name="file-text" color="#2979ff" size="28"
								customStyle="margin: -3px 5px -3px 0"></u-icon>

						</u-cell>
					</block>
				</u-cell-group> -->
				<view class="group_title">发起人信息</view>
				<u-cell-group style="margin-bottom:100px;">
					<u-cell title="流程发起人" :value="detail.form.applyUserName">
					</u-cell>
					<u-cell title="流程发起部门" :value="detail.form.applyDeptName">
					</u-cell>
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
		</view>
	</view>
</template>

<script>
    import { getContractInfo } from '@/api/contract.js';
	import {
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
	export default {
		data() {
			return {
				taskId: '',
				instanceId: '',
				tabs: [{
					name: '合同信息',
				}, {
					name: '流转信息',
				}],
				tabSelected: '合同信息',
				detail: {
					dynamicForm: {},
					form: {},
					draft: {},
					chargeUser: {},
				},
				urls: [],
				index: 0,
				extLabel: [],
				extValue: [],
				files: [],
				uploadFiles: [],
				isStatus: false,
				taskList: [],
				statusText:'',
				statusColor:'',
				hasExt: false,
			}
		},
		onLoad: function(options) {
			this.instanceId = options.id;
			this.taskId = options.taskId;
			let that = this;
			//禁用按钮
			if (options.isStatus == 'false') {
				this.isStatus = false;
			} else {
				this.isStatus = true;
			}
			uni.showLoading({
			  title: '加载中...',
			  mask: true, // 是否显示透明蒙层，防止触摸穿透
			});
			getContractInfo(options.id)
				.then((res) => {
					that.detail = res.data
					that.files = JSON.parse(res.data.draftFiles.fileGroupsJson);
					that.uploadFiles = JSON.parse(res.data.form.uploadFile);
					//解析动态表
					that.extValue = JSON.parse(res.data.form.extData);
					that.extLabel = res.data.dynamicForm.fields;
					// 解析是否显示扩展字段
					if (
					  that.extValue &&
					  Object.keys(that.extValue).length > 0
					) {
					  this.hasExt = true;
					}
					this.setStatusInfo();
					uni.hideLoading();
					
					//查询历史
					//console.log(res.data.form);
					listHistory(res.data.form.instanceId).then( res => {
						this.taskList = res.rows
					})
				});
			
			initsdk(this.$wx);
		},
		mounted: function(){
			
		},
		methods: {
			setStatusInfo(){
				if(this.detail.draft.contractStatus == '0') {
					this.statusText = '拟定中';
					this.statusColor = 'stamp-blue';
				} else if (this.detail.draft.contractStatus == '1') {
					
				} else if (this.detail.draft.contractStatus == '2') {
					this.statusText = '已作废';
					this.statusColor = 'stamp-red';
				} else if (this.detail.draft.contractStatus == '3') {
					this.statusText = '审批中';
					this.statusColor = 'stamp-blue';
				} else if (this.detail.draft.contractStatus == '4') {
					this.statusText = '待签署';
					this.statusColor = 'stamp-blue';
				} else if (this.detail.draft.contractStatus == '5') {
					this.statusText = '待复合';
					this.statusColor = 'stamp-blue';
				} else if (this.detail.draft.contractStatus == '6') {
					if (this.detail.fulfilStatus == '0') {
						this.statusText = '履约中';
						this.statusColor = 'stamp-blue';
					} else if (this.detail.fulfilStatus == '1') {
						this.statusText = '未生效';
						this.statusColor = 'stamp-blue';
					} else if (this.detail.fulfilStatus == '2') {
						this.statusText = '已生效';
						this.statusColor = 'stamp-blue';
					} else if (this.detail.fulfilStatus == '3') {
						this.statusText = '已截止';
						this.statusColor = 'stamp-blue';
					} else if (this.detail.fulfilStatus == '4') {
						this.statusText = '变更中';
						this.statusColor = 'stamp-blue';
					}
				} else if (this.detail.draft.contractStatus == '7') {
					this.statusText = '中止';
					this.statusColor = 'stamp-blue';
				} else if (this.detail.draft.contractStatus == '8') {
					this.statusText = '已结束';
					this.statusColor = 'stamp-blue';
				}
			},
			sectionChange(index) {
				this.index = index;
			},
			clickTab(item) {
				this.tabSelected = item.name;
			},
			preview(file) {
				uni.navigateTo({
					url:'/pages/preview/previewH5?file=' + file.uid + "&contractId=" + this.detail.draft.id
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
				// 	//alert("请求访问文件"+file.uid+",文件大小"+res.data+",请求地址："+HTTP_REQUEST_URL + '/conf/file/qywx/download/');
				// 	let url = HTTP_REQUEST_URL + '/conf/file/qywx/download/' + file.uid + "?token=" + res.data
				// 		.token;
				// 	this.$wx.invoke(
				// 		"previewFile", {
				// 			url: url, // 需要预览文件的地址(必填，可以使用相对路径)
				// 			name: file.name, // 需要预览文件的文件名(不填的话取url的最后部分) 
				// 			size: res.data.size // 需要预览文件的字节大小(必填)
				// 		}
				// 	);
				// }).catch(error => {
				// 	//alert(error);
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

	.head_info_c {
		position: relative;
		background: #FFFFFF;
		box-shadow: 0 0 30px 0 rgba(153, 179, 210, 0.20);
		border-radius: 8px;
		padding: 10px;
		margin: 10px 15px;
	}
	
	.contract-status{
		width: 70px;
		height: 70px;
		text-align: center;
		color: #999;
		font-size: 12px;
		overflow: hidden;
		position: absolute;
		right: 5px;
		top: 40px;
		margin-top: -32px;
		z-index: 0;
	}
	.contract-status > .mui{
		width: 70px;
		height: 70px;
		font-size: 70px;
		position: absolute;
		right: 0;
		top: -8px;
	}
	.contract-status > .txt{
		width: 70px;
		height: 70px;
		line-height: 68px;
		font-size: 10px;
		display: block;
		position: absolute;
		-webkit-transform: rotate(-30deg);
						transform: rotate(-30deg);
	}
	.contract-status.stamp-red { color: #cb0d0d; }
	.contract-status.stamp-red .stampIcon{ fill: #cb0d0d; }
	.contract-status.stamp-blue { color: #25a8e8; }
	.contract-status.stamp-blue .stampIcon{ fill: #25a8e8; }
	.contract-status.stamp-gray { color: #999; }
	.contract-status.stamp-gray .stampIcon{ fill: #999; }
	.contract-status.stamp-green { color: #19b324; }
	.contract-status.stamp-green .stampIcon{ fill: #19b324; }
	.contract-status.stamp-orange { color: #e88725; }
	.contract-status.stamp-orange .stampIcon{ fill: #e88725; }
	.right_c {
		font-size: 14px;
		line-height: 24px;
		color: #606266;
	}
	
	/*印戳印章 Ends*/

</style>