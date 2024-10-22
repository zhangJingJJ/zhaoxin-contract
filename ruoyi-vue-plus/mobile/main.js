import Vue from 'vue'
import App from './App'
import store from './store'
import Cache from './utils/cache'
import util from 'utils/util'
import configs from './config/app.js'
import uView from 'uview-ui'
import {moneyFormat,parseTime} from './utils/validate.js'
import wx from 'weixin-js-sdk'

Vue.use(uView);

// const vconsole = require('vconsole')
// Vue.prototype.$vconsole = new vconsole() // 使用vconsole

Vue.config.productionTip = false
Vue.prototype.$util = util;
Vue.prototype.$wx =wx;
Vue.prototype.$config = configs;
Vue.prototype.$Cache = Cache;
Vue.prototype.$eventHub = new Vue();
Vue.prototype.moneyFormat = moneyFormat;
Vue.prototype.parseTime = parseTime;

App.mpType = 'app'
const app = new Vue({
    ...App,
	store,
	Cache
})
app.$mount()