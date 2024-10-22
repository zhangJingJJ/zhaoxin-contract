<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div slot="header" class="portal-common-title">
        <span>收款合同类型金额</span>
      </div>
      <div
        class="eChart-box-body scroll-custom"
        style="height:150px"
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
import resize from '@/views/dashboard/mixins/resize'
import { getContractType } from '@/api/conf/contractType'
import request from '@/utils/request'
import option from './option'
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
    initData(yAxisData = [], seriesData = []) {
      this.bar1 = echarts.init(this.$refs.bar1)
      //console.log(1111111, seriesData)
      this.bar1.setOption(option(yAxisData, seriesData))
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
