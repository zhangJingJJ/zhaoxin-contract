<template>
  <div id="wps2View" style="height: calc(100vh - 65px); width: calc(100vw - 0px)" />
</template>
<script>
import WebOfficeSDK from '@/static/web-office-sdk-solution-v2.0.5.es.js'
import { getToken } from '@/utils/auth'
export default {
  mounted() {},
  methods: {
    init(fileId) {
      const instance = WebOfficeSDK.init({
        mount: document.querySelector('#wps2View'),
        officeType: 'w',
        appId: 'SX20230920RTMYNA',
        fileId: fileId,
        token: {

          token: getToken(), // 根据自身的业务需求，通过异步请求或者模板输出的方式，取得 token
          timeout: 8 * 24 * 60 * 60 * 1000 // token 超时时间，可配合 refreshToken 配置函数使用，在超时前调用 refreshToken 重新刷新 token

        }
      })
    }
  }
}
</script>

<style scoped></style>
