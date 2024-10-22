<template>
	<view>
		<web-view :src="fullUrl"></web-view>
	</view>
</template>
<script>
import { getPdf } from "@/api/workflow";
import {
	HTTP_REQUEST_URL,
	HEADER,
	TOKENNAME,
	HEADERPARAMS
} from '@/config/app';
import store from '@/store';
export default {
	name: 'App',
	data() {
		return {
			fullUrl: '',//PDF路径
			viewerUrl:'/static/pdf/web/viewer.html',//用来渲染PDF的html
		};
	},
	mounted() {
		var file = this.$route.query.file;
		var contractId = this.$route.query.contractId;
		this.init(file, contractId);
	},
	methods: {
		init(file, contractId){
			uni.showLoading({
				title: '文档加载中'
			});
			let RUrl = HTTP_REQUEST_URL,header = HEADER
			if (store.state.app.token) header[TOKENNAME] = 'Bearer ' + store.state.app.token;
			let that = this;
			uni.request({
				url: RUrl +  '/conf/file/mobilePreview',
				method:  'GET',
				header: header,
				responseType: "arraybuffer",
				data: {fileId:file, contractId:contractId, contractName:'' },
				success: (res) => {
					uni.hideLoading();
					const blob = new Blob([res.data]/*, {type: 'application/xml'}*/)
					const objectUrl = URL.createObjectURL(blob);
					that.fullUrl =that.viewerUrl+'?file='+encodeURIComponent(objectUrl);
				},
				fail: (msg) => {
					reject('请求失败');
				}
			})

		}
	}
};
</script>

