import Vue from "vue";

import Cookies from "js-cookie";

import Element from "element-ui";
import ElTabPaneExt from "el-tab-pane-ext";
import "./assets/styles/element-variables.scss";
//表单设计器
import FormMaking from "@/lib/vue-form-making";
import "@/lib/vue-form-making/dist/FormMaking.css";

import "@/assets/styles/index.scss"; // global css
import "@/assets/styles/ruoyi.scss"; // ruoyi css
import "@/assets/styles/zhaoxin.scss";
import "@/assets/styles/zxcm-theme.scss"; // 统一视觉主题（参考 2.x 品牌色）
import App from "./App";
import store from "./store";
import router from "./router";
import directive from "./directive"; // directive
import plugins from "./plugins"; // plugins
import { download, fetchImageUrl } from "@/utils/request";

import "./assets/icons"; // icon
import "./permission"; // permission control
import { getDicts } from "@/api/system/dict/data";
import { getConfigKey, updateConfigByKey } from "@/api/system/config";

import {
  parseTime,
  resetForm,
  addDateRange,
  selectDictLabel,
  selectDictLabels,
  selectDictLabelsJSON,
  handleTree,
  moneyFormat,
} from "@/utils/ruoyi";
// 分页组件
import Pagination from "@/components/Pagination";
// 自定义表格工具组件
import RightToolbar from "@/components/RightToolbar";
// 富文本组件
import Editor from "@/components/Editor";
// 文件上传组件
import FileUpload from "@/components/FileUpload";
// 文件上传组件
import FileUploadLocal from "@/components/FileUploadLocal";
// 文件上传组件
import FileUploadContract from "@/components/FileUploadContract";
// 图片上传组件
import ImageUpload from "@/components/ImageUpload";
// 图片本地上传组件
import ImageUploadLocal from "@/components/ImageUploadLocal";
// 图片预览组件
import ImagePreview from "@/components/ImagePreview";
// 字典标签组件
import DictTag from "@/components/DictTag";
// 头部标签组件
import VueMeta from "vue-meta";
// 字典数据组件
import DictData from "@/components/DictData";
// 表格组件
import JTable from "@/components/JTable";
import Preview from "@/components/ImagePreview2/index.js";
// 金额组件
import MoneyInput from "@/components/MoneyInput";
import Print from "vue-print-nb";
import ZnModal from "@/components/ZnModal/ZnModal.vue";
import ZnInfoPage from "@/components/ZnInfoPage/ZnInfoPage.vue";

// 全局方法挂载
Vue.prototype.getDicts = getDicts;
Vue.prototype.getConfigKey = getConfigKey;
Vue.prototype.updateConfigByKey = updateConfigByKey;
Vue.prototype.parseTime = parseTime;
Vue.prototype.moneyFormat = moneyFormat;
Vue.prototype.resetForm = resetForm;
Vue.prototype.addDateRange = addDateRange;
Vue.prototype.selectDictLabel = selectDictLabel;
Vue.prototype.selectDictLabels = selectDictLabels;
Vue.prototype.selectDictLabelsJSON = selectDictLabelsJSON;
Vue.prototype.download = download;
Vue.prototype.fetchImageUrl = fetchImageUrl;
Vue.prototype.handleTree = handleTree;
Vue.prototype.$EventBus = new Vue(); // 全局事件总线

// 添加实例属性
Object.assign(Vue.prototype, {
  formValidate: require("./utils/formValidate").default, // 表单验证
});

// 全局组件挂载
Vue.component("DictTag", DictTag);
Vue.component('ZnModal', ZnModal)
Vue.component('ZnInfoPage', ZnInfoPage)
Vue.component("Pagination", Pagination);
Vue.component("RightToolbar", RightToolbar);
Vue.component("Editor", Editor);
Vue.component("FileUpload", FileUpload);
Vue.component("FileUploadLocal", FileUploadLocal);
Vue.component("FileUploadContract", FileUploadContract);
Vue.component("ImageUpload", ImageUpload);
Vue.component("ImageUploadLocal", ImageUploadLocal);
Vue.component("ImagePreview", ImagePreview);
Vue.component("JTable", JTable);
Vue.component("MoneyInput", MoneyInput);

Vue.use(ElTabPaneExt);
Vue.use(directive);
Vue.use(plugins);
Vue.use(FormMaking);
Vue.use(VueMeta);
Vue.use(Preview);
Vue.use(Print);
DictData.install();



/**
 * If you don't want to use mock-server
 * you want to use MockJs for mock api
 * you can execute: mockXHR()
 *
 * Currently MockJs will be used in the production environment,
 * please remove it before going online! ! !
 */

Vue.use(Element, {
  size: Cookies.get("size") || "medium", // set element-ui default size
});

Vue.config.productionTip = false;

new Vue({
  el: "#app",
  router,
  store,
  render: (h) => h(App),
});
