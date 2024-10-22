<template>
  <transition name="el-zoom-in-center">
    <div class="Jpreview-main flow-form-main nohead">
      <div class="Jpreview-main flow-form-main nohead">
        <div class="flow-form" style="padding-left: 30px">
          <h3>系统授权信息</h3>
          <el-form
            ref="form"
            :model="license"
            label-width="100px"
            label-position="left"
          >
            <el-form-item label="授权说明">
              {{ license.info }}
            </el-form-item>
            <el-form-item label="开始时间">
              {{ license.notBefore }}
            </el-form-item>
            <el-form-item label="截止时间">
              {{ license.notAfter }}
            </el-form-item>
            <el-form-item label="授权用户数">
              {{ license.extra.registerAmount }}人
            </el-form-item>
            <el-form-item label="授权时间">
              {{ license.issued }}
            </el-form-item>
          </el-form>
          <h3>服务器信息</h3>
          <el-form ref="form" label-width="100px" label-position="left">
            <el-form-item label="CPU号">
              {{ serverInfo.cpuSerial }}
            </el-form-item>
            <el-form-item label="主板号">
              {{ serverInfo.mainBoardSerial }}
            </el-form-item>
            <el-form-item label="MAC地址">
              {{ serverInfo.macAddress }}
            </el-form-item>
            <el-form-item label="IP">
              {{ serverInfo.ipAddress }}
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </transition>
</template>
<script>
import request from '@/utils/request'
export default {
  data() {
    return {
      loading: false,
      baseUrl: process.env.VUE_APP_BASE_API,
      license: {
        extra: {}
      },
      serverInfo: {}
    }
  },
  created() {
    this.getSystemInfo()
    this.getLicenseInfo()
  },
  methods: {
    getLicenseInfo() {
      this.loading = true
      request({
        url: '/license/licenseInfo',
        method: 'get'
      }).then((res) => {
        this.loading = false
        this.license = res.data
      })
    },
    getSystemInfo() {
      request({
        url: '/license//getServerInfos',
        method: 'get'
      }).then((res) => {
        this.loading = false
        this.serverInfo = res.data
      })
    }
  }
}
</script>
<style lang="stylus" scoped>
body h3:before,
.form-box .panel-form-body h5:before {
  content: " ";
  border-left: 4px solid #1890ff;
  border-radius: 4px;
  margin-right: 0.6em;
  font-size: 0.9em;
  position: relative;
  top: 0em;
}
</style>
