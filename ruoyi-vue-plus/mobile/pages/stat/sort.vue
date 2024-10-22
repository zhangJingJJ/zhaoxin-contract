<template>
	<view>
		<view style="display: flex; justify-content: space-between">
			<view style="display: flex; align-items: center; width: 70%" @click="setSort">
				合同发起时间
				<svg t="1709175364547" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="5435" width="16" height="16">
					<path d="M256 576 768 576 512 832Z" p-id="5436" :fill="fillUp"></path>
					<path d="M768 448 256 448 512 192Z" p-id="5437" :fill="fillDown"></path>
				</svg>
			</view>
			<view @click="showFilterPane = true">
				<svg t="1709189656489" class="icon" viewBox="0 0 1024 1024" version="1.1" xmlns="http://www.w3.org/2000/svg" p-id="6391" width="12" height="12">
					<path
						d="M677.895912 520.349589v311.537772c0 20.070143-10.239869 38.665745-26.910376 48.905614l-219.870465 135.248189c-16.957223 10.403707-38.092312 10.608504-55.213374 0.491514a57.261347 57.261347 0 0 1-27.770524-49.438087V525.510483L31.637304 94.821596A58.57205 58.57205 0 0 1 26.230653 35.266518 54.803779 54.803779 0 0 1 75.177227 3.604843L948.35133 0.00041c20.889333-0.081919 40.058367 12.124005 49.397128 31.456877a58.57205 58.57205 0 0 1-5.365692 59.800834l-314.527814 429.091468z"
						:fill="filterColor"
					></path>
				</svg>
			</view>
		</view>
		<u-popup :show="showFilterPane" mode="right" :round="10" @close="showFilterPane = false">
			<view>
				<view class="filterPane">
					<view class="filterGroup">
						<text>合同状态</text>
						<view class="itemGroup">
							<u-button
								class="filterItem"
								:class="{ 'button-active': item.selected }"
								:key="index"
								@click="changeStatus(item)"
								size="small"
								:text="item.text"
								v-for="(item, index) in status"
							></u-button>
						</view>
					</view>
					<view class="filterGroup">
						<text>我方主体</text>
						<view class="itemGroup">
							<u--input placeholder="我方主体名" border="surround" v-model="form.subject" fontSize="13"></u--input>
						</view>
					</view>
					<view class="filterGroup">
						<text>相对方</text>
						<view class="itemGroup">
							<u--input placeholder="相对方名" border="surround" v-model="form.partner" fontSize="13"></u--input>
						</view>
					</view>
					<view class="filterGroup">
						<text>合同生效时间</text>
						<view class="itemGroup" style="position: relative">
							<view
								class="date-input"
								style="margin-right: 30px"
								@click="
									datePickerShow = true;
									datePickerType = 'effectiveTimeRange1';
								"
							>
								{{ parseTime(form.effectiveTimeRange.length > 0 ? form.effectiveTimeRange[0] : '', "{y}-{m}-{d}") }}
							</view>
							<view class="picker-split"></view>
							<view
								class="date-input"
								@click="
									datePickerShow = true;
									datePickerType = 'effectiveTimeRange2';
								"
							>
								{{ parseTime(form.effectiveTimeRange.length > 1 ? form.effectiveTimeRange[1] : '', "{y}-{m}-{d}") }}
							</view>
						</view>
					</view>
					<view class="filterGroup">
						<text>合同截止时间</text>
						<view class="itemGroup" style="position: relative">
							<view
								class="date-input"
								style="margin-right: 30px"
								@click="
									datePickerShow = true;
									datePickerType = 'endTimeRange1';
								"
							>
								{{ parseTime(form.endTimeRange.length > 0 ? form.endTimeRange[0] : '', "{y}-{m}-{d}") }}
							</view>
							<view class="picker-split"></view>
							<view
								class="date-input"
								@click="
									datePickerShow = true;
									datePickerType = 'endTimeRange2';
								"
							>
								{{ parseTime(form.endTimeRange.length > 1 ? form.endTimeRange[1] : '', "{y}-{m}-{d}") }}
							</view>
						</view>
					</view>
				</view>
				<u-datetime-picker
					:maxDate="4102488682000"
					@cancel="datePickerShow = false"
					@confirm="dateTimeSelected"
					:show="datePickerShow"
					v-model="datePickerValue"
					mode="date"
				></u-datetime-picker>
				<view style="display: flex; position: absolute; width: 100%; bottom: 0">
					<u-button text="重置" @click="reset"></u-button>
					<u-button type="primary" color="rgb(69,160,215)" text="确定" @click="confirm"></u-button>
				</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
export default {
	data() {
		return {
			sort: 'default',
			fillUp: 'rgb(192,196,204)',
			fillDown: 'rgb(192,196,204)',
			colorH: 'rgb(24,144,255)',
			color: 'rgb(192,196,204)',
			filterColor: 'rgb(192,196,204)',
			showFilterPane: false,
			datePickerShow: false,
			datePickerValue: Number(new Date()),
			datePickerType: '',
			status: [
				{
					text: '审核中',
					value: '3',
					selected: false
				},
				{
					text: '待盖章',
					value: '4',
					selected: false
				},
				{
					text: '待复核',
					value: '5',
					selected: false
				},
				{
					text: '履约中',
					value: '6',
					selected: false
				},
				{
					text: '中止',
					value: '7',
					selected: false
				},
				{
					text: '已结束',
					value: '8',
					selected: false
				},
				{
					text: '作废',
					value: '2',
					selected: false
				}
			],
			form: {
				subject: undefined,
				partner: undefined,
				contractStatus: [],
				effectiveTimeRange: [],
				endTimeRange: []
			}
		};
	},
	methods: {
		setSort() {
			if (this.sort == 'default') {
				this.sort = 'ascending';
				this.fillUp = this.colorH;
				this.fillDown = this.color;
				this.$emit('changeSort', this.sort);
			} else if (this.sort == 'ascending') {
				this.sort = 'descending';
				this.fillUp = this.color;
				this.fillDown = this.colorH;
				this.$emit('changeSort', this.sort);
			} else if (this.sort == 'descending') {
				this.sort = 'default';
				this.fillUp = this.color;
				this.fillDown = this.color;
				this.$emit('changeSort', this.sort);
			}
		},
		dateTimeSelected(data) {
			if (this.datePickerType == 'effectiveTimeRange1') {
				this.form.effectiveTimeRange[0] = data.value;
			} else if (this.datePickerType == 'effectiveTimeRange2') {
				if(this.form.effectiveTimeRange.length>0){
					this.form.effectiveTimeRange[1] = data.value;
				} else {
					this.form.effectiveTimeRange[0] = '';
					this.form.effectiveTimeRange[1] = data.value;
				}
			} else if (this.datePickerType == 'endTimeRange1') {
				this.form.endTimeRange[0] = data.value;
			} else if (this.datePickerType == 'endTimeRange2') {
				if(this.form.endTimeRange.length>0){
					this.form.endTimeRange[1] = data.value;
				} else {
					this.form.endTimeRange[0] = '';
					this.form.endTimeRange[1] = data.value;
				}
			}
			this.datePickerShow = false;
		},
		setFilter() {
			//根据搜索条件判断是否高亮filter
			
			//有相对方和主体信息高亮
			if(this.form.subject || this.form.partner) {
				this.filterColor = this.colorH;
				return 
			}
			
			//有合同状态条件高亮
			if(this.getForm().contractStatus.length>0) {
				this.filterColor = this.colorH;
				return 
			}
			
			//有时间范围高亮
			if(this.form.effectiveTimeRange.length>0 || this.form.endTimeRange.length>0){
				this.filterColor = this.colorH;
				return 
			}
			
			//什么都没有
			this.filterColor = this.color;
		},
		changeStatus(item) {
			if (item.selected == true) {
				item.selected = false;
			} else {
				item.selected = true;
			}
		},
		reset(){
			this.form =  {
				subject: undefined,
				partner: undefined,
				contractStatus: [],
				effectiveTimeRange: [],
				endTimeRange: []
			};
			this.status.forEach((item) => {
				item.selected = false;
			});
		},
		getForm() {
			this.form.contractStatus = [];
			this.status.forEach((item) => {
				if (item.selected) {
					this.form.contractStatus.push(item.value);
				}
			});
			return this.form;
		},
		confirm() {
			//验证
			if(this.form.effectiveTimeRange.length>0){
				if(this.form.effectiveTimeRange[0] == ''){
					this.$util.Tips({
						title: '请完善合同生效时间',
						//icon: 'success'
					});
					return;
				}
				if(this.form.effectiveTimeRange.length == 1){
					this.$util.Tips({
						title: '请完善合同生效时间',
						//icon: 'success'
					});
					return;
				}
			}
			if(this.form.endTimeRange.length>0){
				if(this.form.endTimeRange[0] == ''){
					this.$util.Tips({
						title: '请完善合同截止时间',
						//icon: 'success'
					});
					return;
				}
				if(this.form.endTimeRange.length == 1){
					this.$util.Tips({
						title: '请完善合同截止时间',
						//icon: 'success'
					});
					return;
				}
			}
			this.showFilterPane = false;
			this.setFilter();
			this.$emit('filterConfirm', this.getForm());
		}
	}
};
</script>

<style lang="scss">
.filterPane {
	font-size: 14px;
	padding: 10px;
	width: 320px;
	.filterGroup {
		border-bottom: 1px solid #eee;
		margin-top: 15px;
		margin-bottom: 20px;
		.itemGroup {
			padding: 10px 3px;
			display: flex;
			justify-content: space-between;
			flex-wrap: wrap;

			.filterItem {
				margin: 0;
				margin-bottom: 10px;
				width: 90px;
			}
		}
	}
	.picker-split {
		position: absolute;
		top: 50%;
		left: 50%;
		width: 15px;
		height: 1px;
		background-color: #d8d8d8;
		transform: translate(-50%, -50%);
	}
	.date-input {
		height: 30px;
		line-height: 30px;
		border-radius: 15px;
		background-color: #f7f7f8;
		padding: 0 20px;
		box-sizing: border-box;
		font-size: 12px;
		flex: 1;
	}
	.button-active {
		border-color: rgb(24, 144, 255) !important;
	}
}
</style>
