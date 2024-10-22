<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div slot="header" class="portal-common-title">
        <span>收款合同金额月度统计</span>
      </div>
      <div
        class="eChart-box-body scroll-custom"
        style="height: calc(100vh - 493px)"
      >
        <div
          id="bar1"
          ref="bar1"
          style="width: 100%; height: 100%"
        />
      </div>
    </el-card>
  </div>
</template>

<script>
import echarts from 'echarts'
import resize from '../../../dashboard/mixins/resize'
import { getContractType } from '@/api/conf/contractType'
import request from '@/utils/request'
import option from './option'
// 职称结构图表
var colorList = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc']
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      bar1: undefined
    }
  },
  mounted() {
    this.initData()
  },
  methods: {
    initData(xAxisData = [], seriesData1 = [], seriesData2 = []) {
      this.bar1 = echarts.init(this.$refs.bar1)
      const opt = option(xAxisData, seriesData1.data, seriesData2.data)
      this.bar1.setOption(opt)
      setTimeout(() => {
        this.$nextTick(() => {
          this.bar1.resize()
        })
      }, 50)
    }
  }
}
</script>

<style scoped lang="scss">

</style>
