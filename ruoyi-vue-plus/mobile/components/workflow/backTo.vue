<template>
	<u-popup :show="visible" mode="bottom" @close="close" border-radius="14">
		<div style="padding: 20px">
			<u--form labelPosition="left" labelWidth="80" :model="model1" ref="uForm">
				<u-form-item label="驳回意见" prop="txt" borderBottom ref="item1">
					<u--input v-model="model1.txt" border="none" placeholder="请输入驳回意见"></u--input>
				</u-form-item>
				<u-form-item label="驳回到" prop="toTask" @click="showSelectTask" v-if="!taskConfig.rejectNodeName">
					<u--input
						v-model="model1.selectedTask.name"
						disabled
						disabledColor="#ffffff"
						placeholder="请选择驳回到的节点"
						border="none"
						style="min-width: 200px"
					></u--input>
					<u-icon slot="right" name="arrow-right"></u-icon>
					<u-picker
						ref="utaskPicker"
						:show="showTasks"
						:columns="tasks"
						keyName="name"
						:loading="taskLoading"
						@cancel="showTasks = false"
						@confirm="taskSelect"
					></u-picker>
					<!-- <u-action-sheet :show="showTasks" cancelText="取消" :actions="tasks" title="请选择任务节点"
						@close="showTasks = false" @select="taskSelect">
					</u-action-sheet> -->
				</u-form-item>
				<u-form-item label="驳回设置" prop="rejectConfig" borderBottom v-if="taskConfig.rejectConfig == 'custome'">
					 <u-radio-group
					    v-model="model1.rejectConfig"
					    placement="column"
					  >
					    <u-radio
					      :customStyle="{marginBottom: '8px'}"
					      v-for="(item, index) in rejectOptions"
					      :key="index"
					      :label="item.name"
					      :name="item.id"
					    >
					    </u-radio>
					  </u-radio-group>
				</u-form-item>
			</u--form>
			<u-button :disabled="isSubmit" type="primary" style="margin-top: 40px" @tap="submit">确认驳回</u-button>
		</div>
	</u-popup>
</template>

<script>
import { backTasks, jumpTo } from '@/api/qywx.js';
export default {
	data() {
		return {
			instanceId: undefined,
			taskId: undefined,
			visible: false,
			model1: {
				selectedTask: {},
				rejectConfig: '',
			},
			showTasks: false,
			tasks: [],
			isSubmit: false,
			taskLoading: false,
			rejectOptions: [
				{ id: 'reAudit', name: '驳回后，重新审批' },
				{ id: 'back', name: '驳回后，直接提交给我' }
			],
			taskConfig: {}
		};
	},
	methods: {
		close() {
			this.visible = false;
		},
		show(instanceId, taskId, taskConfig) {
			this.visible = true;
			this.tasks = [];
			this.instanceId = instanceId;
			this.taskId = taskId;
			this.taskLoading = true;
			this.taskConfig = taskConfig;
			if (taskConfig.rejectConfig && taskConfig.rejectConfig != 'custome') {
				this.model1.rejectConfig = taskConfig.rejectConfig;
			}
			backTasks(this.instanceId, this.taskId).then((res) => {
				if (res.data.length > 0) {
					this.tasks.push(res.data);
					//this.tasks = res.data;
					this.taskLoading = false;
				}
			});
		},
		taskSelect(data) {
			this.model1.selectedTask = data.value[0];
			this.showTasks = false;
			//console.log('选择的内容', data);
		},
		showSelectTask() {
			if (this.tasks.length == 0) {
				let that = this;
				that.$util.Tips({
					title: '当前任务不可驳回'
					//icon: 'success'
				});
			} else {
				this.showTasks = true;
			}
		},
		submit() {
			this.isSubmit = true;
			if (this.model1.txt && this.model1.selectedTask.id) {
				jumpTo(this.instanceId, this.taskId, 
					this.model1.selectedTask.id, 
					this.model1.selectedTask.name,
					this.model1.txt, 
					this.model1.rejectConfig).then((res) => {
					this.visible = false;
					if (res.code == 200) {
						this.$util.Tips(
							{
								title: '驳回成功',
								icon: 'success'
							},
							{
								tab: 3,
								url: '/pages/workflow/index'
							}
						);
					}
				});
			} else if (this.taskConfig.rejectNodeName) {
				jumpTo(this.instanceId, this.taskId,
					'', 
					this.taskConfig.rejectNodeName,
					this.model1.txt, 
					this.model1.rejectConfig).then((res) => {
					this.visible = false;
					if (res.code == 200) {
						this.$util.Tips(
							{
								title: '驳回成功',
								icon: 'success'
							},
							{
								tab: 3,
								url: '/pages/workflow/index'
							}
						);
					}
				});
			}
			else {
				uni.showToast({
					title: '驳回意见/驳回节点必填',
					icon: 'error',
					duration: 2000
				});
				this.isSubmit = false;
			}
		}
	}
};
</script>

<style></style>
