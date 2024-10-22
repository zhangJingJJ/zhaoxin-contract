<template>
	<view>
		<div style="display: flex">
			<div id="viewFileContainer"
				v-if="viewFile == 'office' || viewFile == 'pdf'">
				<OnlyOffice style="flex: 1" ref="onlyoffice" @pluginLoaded="pluginLoadedFunction"></OnlyOffice>
			</div>
			<img v-show="viewFile == 'image'" :src="imageUrl" style=" width: calc(100vw - 0px);"></img>
		</div>
	</view>
</template>

<script>
	import OnlyOffice from "./onlyoffice.vue";
	import { getUrl } from "@/api/workflow";
	import store from '@/store';
	import {
		HTTP_REQUEST_URL,
		HEADER,
		TOKENNAME,
		HEADERPARAMS
	} from '@/config/app';
	export default {
		components: {
			OnlyOffice
		},

		data() {
			return {
				imageUrl:'',
				viewFile: '',
			}
		},
		mounted() {
			var file = this.$route.query.file;
			this.loadDoc(file, "");
		},
		methods: {
			loadDoc(fileId, contractId) {
				getUrl(fileId, "CONTRACT", contractId, "false", "false").then((res) => {
					this.fileName = res.data.fileName;
					//获取最后一个.的位置 
					var index = this.fileName.lastIndexOf(".");
					//获取后缀
					var ext = this.fileName.substring(index + 1);
					if (ext == "png" || ext == "jpg" || ext == "jpeg" || ext == "gif") {
						this.viewFile = "image";
						this.imageUrl =
							HTTP_REQUEST_URL +
							"/conf/file/download/" +
							fileId +
							"?token=Bearer " +
							store.state.app.token;
						// } else if (ext == "pdf") {
						//   this.viewFile = "pdf";
						//   this.url =
						//     this.baseURL +
						//     "/conf/file/download/" +
						//     fileId +
						//     "?token=Bearer " +
						//     getToken();
						//   this.$refs.pdfView.loadPdf(this.url);
					} else if (res.data.editorType == "onlyoffice") {
						this.viewFile = "office";
						this.$nextTick(() => {
							this.viewFile = "office";
							this.$refs.onlyoffice.loadDoc(
								fileId,
								"CONTRACT",
								contractId,
								"false"
							);
						});
					}
				});
			},
		}
	}
</script>

<style>

</style>