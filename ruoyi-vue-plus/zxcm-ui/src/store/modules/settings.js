import defaultSettings from '@/settings'
import { getConfig } from "@/api/config";
import Cookies from "js-cookie";

const { sideTheme, showSettings, topNav, tagsView, fixedHeader, sidebarLogo, dynamicTitle } = defaultSettings

const storageSetting = JSON.parse(localStorage.getItem('layout-setting')) || ''
const state = {
  title: '',
  theme: storageSetting.theme || '#4361ee',
  sideTheme: storageSetting.sideTheme || sideTheme,
  showSettings: showSettings,
  topNav: storageSetting.topNav === undefined ? topNav : storageSetting.topNav,
  tagsView: storageSetting.tagsView === undefined ? tagsView : storageSetting.tagsView,
  fixedHeader: storageSetting.fixedHeader === undefined ? fixedHeader : storageSetting.fixedHeader,
  sidebarLogo: storageSetting.sidebarLogo === undefined ? sidebarLogo : storageSetting.sidebarLogo,
  dynamicTitle: storageSetting.dynamicTitle === undefined ? dynamicTitle : storageSetting.dynamicTitle,
  companyName: Cookies.get("companyName"),
  copyright: Cookies.get("copyright"),
  systemName: Cookies.get("systemName"),
  tianyanchaEnable: Cookies.get("tianyanchaEnable"),
  usccEnable: Cookies.get("usccEnable"),
  reviseEnable: Cookies.get("reviseEnable"),
  templateMergeEnable: Cookies.get("templateMergeEnable"),
  drafterTask: Cookies.get("drafterTask"),
  dingEnabled: Cookies.get("dingEnabled"),
}
const mutations = {
  CHANGE_SETTING: (state, { key, value }) => {
    if (state.hasOwnProperty(key)) {
      state[key] = value
    }
  },
  SET_COMPANYCONFIG: (state, res) => {
    state['companyName'] = res.companyName;
    state['copyright'] = res.copyright;
    state['systemName'] = res.systemName;
    state['tianyanchaEnable'] = res.tianyanchaEnable;
    state['usccEnable'] = res.usccEnable;
    state['reviseEnable'] = res.reviseEnable;
    state['templateMergeEnable'] = res.templateMergeEnable;
    state['drafterTask'] = res.drafterTask? res.drafterTask: '';
    state['dingEnabled'] = res.dingEnabled;
    Cookies.set("companyName", res.companyName);
    Cookies.set("copyright", res.copyright);
    Cookies.set("systemName", res.systemName);
    Cookies.set("tianyanchaEnable", res.tianyanchaEnable);
    Cookies.set("usccEnable", res.usccEnable);
    Cookies.set("reviseEnable", res.reviseEnable);
    Cookies.set("templateMergeEnable", res.templateMergeEnable);
    Cookies.set("drafterTask", res.drafterTask? res.drafterTask: '');
    Cookies.set("dingEnabled", res.dingEnabled);
  },
}

const actions = {
  // 修改布局设置
  changeSetting({ commit }, data) {
    commit('CHANGE_SETTING', data)
  },
  // 设置网页标题
  setTitle({ commit }, title) {
    state.title = title
  },
  // 获取网站设置
  getCompanyConfig({ commit, state }) {
    return new Promise((resolve, reject) => {
      getConfig()
        .then((response) => {
          commit("SET_COMPANYCONFIG", response.data);
        })
        .catch((error) => {
          reject(error);
        });
    });
  },
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}

