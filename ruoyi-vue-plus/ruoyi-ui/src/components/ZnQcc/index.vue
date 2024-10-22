<template>
  <div>
    <ZnModal
      ref="ZnModal"
      :footer="false"
      title="企业信用查询"
      width="1200px"
      body-padding="0px"
      :before-close="handleBeforeClose"
    >
      <div slot="header">
        <div style="font-size: 16px; padding: 16px; font-weight: 700">
          <i class="el-icon-s-platform" style="margin-right: 5px" />
          企业信用查询
        </div>
      </div>
      <div style="padding: 16px">
        <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
          <el-tab-pane label="企业工商详细信息" name="ZnQccTab1" />
          <el-tab-pane label="企业被执行人信息" name="ZnQccTab2" />
          <el-tab-pane label="企业失信人信息" name="ZnQccTab3" />
          <el-tab-pane label="严重违法信息" name="ZnQccTab4" />
          <el-tab-pane label="企业动产抵押列表" name="ZnQccTab5" />
        </el-tabs>
        <component
          :is="activeName"
          v-if="keyword"
          :keyword="keyword"
          :form="formPorps"
        />
      </div>
    </ZnModal>
  </div>
</template>
<script>
import ZnModal from '../ZnModal/ZnModal.vue'
import ZnQccTab1 from './Tab1.vue'
import ZnQccTab2 from './Tab2.vue'
import ZnQccTab3 from './Tab3.vue'
import ZnQccTab4 from './Tab4.vue'
import ZnQccTab5 from './Tab5.vue'
import { getTycBasicInfo } from '@/api/tianyan'
export default {
  components: {
    ZnModal,
    ZnQccTab1,
    ZnQccTab2,
    ZnQccTab3,
    ZnQccTab4,
    ZnQccTab5
  },
  data() {
    return {
      activeName: 'ZnQccTab1',
      keyword: undefined,
      formPorps: {
        zyrylist: [],
        errlist: [],
        gdlist: [],
        bzxrJsonObject: [],
        sxrJsonObject: [],
        wfxxJsonObject: [],
        dyJsonObject: [],
        creditCode: '', // 统一社会信用代码
        name: '', // 企业名称
        legalPersonName: '', // 法定代表人
        companyOrgType: '', // 类型
        estiblishTime: '', // 成立日期
        regCapital: '', // 注册资本
        actualCapital: '', // 实缴资本
        approvedTime: '', // 核准日期
        regInstitute: '', // 登记机关
        regStatus: '', // 经营状态
        regLocation: '', // 住所
        businessScope: '', // 经营范围
        fromTime: '', // 营业限期自
        toTime: '', // 营业限期至
        orgNumber: '', // 组织机构代码
        udpateTime: '' // 最细更新时间
      },
      forceUpdate: 'false'
    }
  },
  methods: {
    handleClick(tab, event) {
      // console.log(tab, event);
    },
    async loadData() {
      this.loading = true
      this.formPorps = {
        zyrylist: [],
        errlist: [],
        gdlist: [],
        bzxrJsonObject: [],
        sxrJsonObject: [],
        wfxxJsonObject: [],
        dyJsonObject: [],
        creditCode: '', // 统一社会信用代码
        name: '', // 企业名称
        legalPersonName: '', // 法定代表人
        companyOrgType: '', // 类型
        estiblishTime: '', // 成立日期
        regCapital: '', // 注册资本
        actualCapital: '', // 实缴资本
        approvedTime: '', // 核准日期
        regInstitute: '', // 登记机关
        regStatus: '', // 经营状态
        regLocation: '', // 住所
        businessScope: '', // 经营范围
        fromTime: '', // 营业限期自
        toTime: '', // 营业限期至
        orgNumber: '', // 组织机构代码
        udpateTime: '' // 最细更新时间
      }
      const { data } = await getTycBasicInfo({
        keyword: this.keyword,
        forceUpdate: this.forceUpdate
      })
      this.formPorps = data || {}
      this.loading = false
    },
    open(keyword = undefined) {
      this.$nextTick(() => {
        this.$refs.ZnModal.open()
        this.activeName = 'ZnQccTab1'
      })
      this.keyword = keyword
      this.loadData()
    },
    handleBeforeClose(done) {
      this.$emit('handleClose')
      done()
    }
  }
}
</script>
<style lang="scss" scoped>
::v-deep {
  .el-tabs--card > .el-tabs__header {
    border-bottom: 0 !important;
    margin-bottom: 0;
  }
  .el-tabs--card > .el-tabs__header .el-tabs__item.is-active {
    background: #0a84ff;
    color: #ffffff;
    border-color: #0a84ff;
  }
  .el-tabs--card > .el-tabs__header .el-tabs__item.is-active:first-child {
    border-top-left-radius: 4px;
  }
}
</style>
