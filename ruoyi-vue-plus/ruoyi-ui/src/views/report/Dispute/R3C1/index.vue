<template>
  <div>
    <el-card shadow="never" class="portal-eChart-box">
      <div slot="header" style="display: flex;align-items: center;justify-content: space-between;" class="portal-common-title">
        <span>争议金额分析</span>
        <el-date-picker
          v-model="queryParams.year"
          size="mini"
          style="width: 100px"
          value-format="yyyy"
          type="year"
          placeholder="请选择..."
          @change="initBar1"
        />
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
import { getDisputeMonthMoney } from '@/api/report'
import dayjs from 'dayjs'
// 职称结构图表
var colorList = ['#5470c6', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc']
export default {
  mixins: [resize],
  dicts: ['CONTRACT_CURRENCY'],
  data() {
    return {
      queryParams: { year: dayjs().format('YYYY') },
      bar1: undefined
    }
  },
  mounted() {
    this.initBar1()
  },
  methods: {
    async initBar1() {
      const res = await getDisputeMonthMoney(this.queryParams)
      //console.log(111, res)
      this.bar1 = echarts.init(this.$refs.bar1)
      const opt = option(res.data.case, res.data.dispute)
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
